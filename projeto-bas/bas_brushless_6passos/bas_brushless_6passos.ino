/*
  Projeto BAS - Acionamento de motor brushless (BLDC) com ponte H trifasica
  Comutacao de 6 passos em malha aberta, velocidade por PWM.

  Placa:  Arduino Uno ou Nano (ATmega328P)
  Driver: 3x IR2101 (HIN = chave de cima, LIN = chave de baixo de cada fase)

  ATENCAO
  - O IR2101 nao tem protecao contra curto nem dead-time proprio.
    Mantenha a logica AND/NOT no hardware. O codigo tambem protege, mas
    nao confie so no software.
  - Primeiro rode com MODO_TESTE 1, com LEDs ou osciloscopio no lugar da ponte.
  - Na bancada: fonte com limite de corrente, comece com tensao baixa,
    teste a ponte com carga resistiva antes do motor.
  - Malha aberta: sem sensor, o motor pode perder o passo e esquentar.
    O controle sensorless (BEMF) e a etapa seguinte.
*/

#define MODO_TESTE 1   // 1 = passos lentos para conferir os sinais | 0 = gira o motor

// ---------- Pinos ----------
// Chaves de cima (PWM). 9 e 10 = Timer1, 3 = Timer2.
// Nao use 5 e 6: sao do Timer0, que o millis() e o micros() usam.
const uint8_t AH = 9;
const uint8_t BH = 10;
const uint8_t CH = 3;
// Chaves de baixo (so liga/desliga)
const uint8_t AL = 2;
const uint8_t BL = 4;
const uint8_t CL = 7;

const uint8_t PIN_POT    = A0;  // potenciometro de velocidade
const uint8_t PIN_ENABLE = 8;   // chave para GND: fechada (LOW) = motor liberado

// ---------- Parametros ----------
const uint8_t  DEAD_TIME_US    = 5;      // tempo morto entre um passo e outro
const uint8_t  DUTY_MIN        = 20;     // PWM 0-255
const uint8_t  DUTY_MAX        = 230;    // abaixo de 255 para o bootstrap do IR2101 recarregar
const uint8_t  DUTY_ALINHA     = 40;     // PWM usado para alinhar o rotor na partida
const uint16_t TEMPO_ALINHA_MS = 300;
const uint32_t PERIODO_PARTIDA_US = 20000; // tempo de cada passo na partida (lento)
const uint32_t PERIODO_MAX_US     = 20000; // potenciometro no minimo
const uint32_t PERIODO_MIN_US     = 1500;  // potenciometro no maximo
const uint8_t  PARES_DE_POLOS     = 7;     // ajuste para o seu motor (so para o rpm no Serial)

// ---------- Tabela dos 6 passos ----------
enum EstadoFase { FASE_OFF, FASE_VCC, FASE_GND };

const EstadoFase TABELA[6][3] = {
  //  A          B          C
  { FASE_VCC, FASE_GND, FASE_OFF },  // passo 1
  { FASE_VCC, FASE_OFF, FASE_GND },  // passo 2
  { FASE_OFF, FASE_VCC, FASE_GND },  // passo 3
  { FASE_GND, FASE_VCC, FASE_OFF },  // passo 4
  { FASE_GND, FASE_OFF, FASE_VCC },  // passo 5
  { FASE_OFF, FASE_GND, FASE_VCC },  // passo 6
};

const uint8_t PINO_ALTO[3]  = { AH, BH, CH };
const uint8_t PINO_BAIXO[3] = { AL, BL, CL };

// ---------- Estado ----------
uint8_t  passo = 0;
uint32_t periodoUs = PERIODO_PARTIDA_US;
uint32_t ultimoPassoUs = 0;
uint32_t ultimoPrintMs = 0;
bool     parado = true;

// ---------- Ponte ----------
void desligaTudo() {
  for (uint8_t f = 0; f < 3; f++) {
    analogWrite(PINO_ALTO[f], 0);
    digitalWrite(PINO_BAIXO[f], LOW);
  }
}

// Sempre desliga a chave oposta ANTES de ligar a outra.
// Nunca ha alto e baixo da mesma fase ligados juntos.
void setFase(uint8_t f, EstadoFase estado, uint8_t duty) {
  switch (estado) {
    case FASE_VCC:
      digitalWrite(PINO_BAIXO[f], LOW);
      analogWrite(PINO_ALTO[f], duty);
      break;
    case FASE_GND:
      analogWrite(PINO_ALTO[f], 0);
      digitalWrite(PINO_BAIXO[f], HIGH);
      break;
    default: // FASE_OFF
      analogWrite(PINO_ALTO[f], 0);
      digitalWrite(PINO_BAIXO[f], LOW);
      break;
  }
}

void aplicaPasso(uint8_t p, uint8_t duty) {
  desligaTudo();
  delayMicroseconds(DEAD_TIME_US);   // dead-time
  for (uint8_t f = 0; f < 3; f++) {
    setFase(f, TABELA[p][f], duty);
  }
}

// ---------- Setup ----------
void setup() {
  for (uint8_t f = 0; f < 3; f++) {
    pinMode(PINO_ALTO[f], OUTPUT);
    pinMode(PINO_BAIXO[f], OUTPUT);
  }
  desligaTudo();                      // ponte desligada antes de qualquer coisa
  pinMode(PIN_ENABLE, INPUT_PULLUP);

  // PWM de ~31 kHz nos pinos 9, 10 (Timer1) e 3 (Timer2).
  // O padrao de ~490 Hz e baixo demais para motor (barulho e corrente ruim).
  TCCR1B = (TCCR1B & 0b11111000) | 0x01;
  TCCR2B = (TCCR2B & 0b11111000) | 0x01;

  Serial.begin(115200);
  Serial.println(MODO_TESTE ? F("MODO TESTE: 1 passo por segundo") : F("MODO MOTOR"));
}

// ---------- Modo teste ----------
void loopTeste() {
  if (digitalRead(PIN_ENABLE) == HIGH) { desligaTudo(); return; }

  static uint32_t ultimo = 0;
  if (millis() - ultimo < 1000) return;
  ultimo = millis();

  aplicaPasso(passo, 128);  // 50% no lado alto: LED aceso mais fraco
  Serial.print(F("Passo ")); Serial.print(passo + 1); Serial.print(F(": "));
  const char* nomes[] = { "OFF", "VCC", "GND" };
  for (uint8_t f = 0; f < 3; f++) {
    Serial.print((char)('A' + f)); Serial.print('=');
    Serial.print(nomes[TABELA[passo][f]]); Serial.print(' ');
  }
  Serial.println();
  passo = (passo + 1) % 6;
}

// ---------- Modo motor ----------
void loopMotor() {
  if (digitalRead(PIN_ENABLE) == HIGH) {
    desligaTudo();
    parado = true;
    return;
  }

  uint16_t pot = analogRead(PIN_POT);
  uint32_t periodoAlvo = map(pot, 0, 1023, PERIODO_MAX_US, PERIODO_MIN_US);
  uint8_t  duty        = map(pot, 0, 1023, DUTY_MIN, DUTY_MAX); // mais rapido = mais tensao

  if (parado) {
    // Partida: alinha o rotor num passo conhecido, depois comeca devagar
    passo = 0;
    aplicaPasso(passo, DUTY_ALINHA);
    delay(TEMPO_ALINHA_MS);
    periodoUs = PERIODO_PARTIDA_US;
    ultimoPassoUs = micros();
    parado = false;
  }

  uint32_t agora = micros();
  if (agora - ultimoPassoUs >= periodoUs) {
    ultimoPassoUs = agora;
    passo = (passo + 1) % 6;
    aplicaPasso(passo, duty);

    // Rampa: muda no maximo 2% por passo, para o rotor acompanhar
    uint32_t ajuste = max(periodoUs / 50, (uint32_t)1);
    if (periodoUs > periodoAlvo + ajuste)      periodoUs -= ajuste;
    else if (periodoUs + ajuste < periodoAlvo) periodoUs += ajuste;
  }

  if (millis() - ultimoPrintMs >= 500) {
    ultimoPrintMs = millis();
    // 6 passos = 1 volta eletrica; volta mecanica = volta eletrica / pares de polos
    uint32_t rpm = 60000000UL / (6UL * periodoUs * PARES_DE_POLOS);
    Serial.print(F("duty=")); Serial.print(duty);
    Serial.print(F(" periodo_us=")); Serial.print(periodoUs);
    Serial.print(F(" rpm~")); Serial.println(rpm);
  }
}

void loop() {
#if MODO_TESTE
  loopTeste();
#else
  loopMotor();
#endif
}
