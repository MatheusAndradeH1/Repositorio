//Maurício Yago Miranda dos Santos - 241949
//Matheus Ribeiro de Andrade - 221534
//Ori Kao Minohara - 247429
//Ana Carolina Ramalho da Silva - 248317

#include <stdio.h>

int main() {
    int inicio = 50; // Início do intervalo
    int fim = 100;  // Fim do intervalo
    int multiplo = 21; // O número cujos múltiplos estamos procurando

    // Encontre o primeiro múltiplo de 21 dentro do intervalo
    int primeiro_multiplo = (inicio % multiplo == 0) ? inicio : (inicio / multiplo + 1) * multiplo;

    // Percorra o intervalo a partir do primeiro múltiplo de 21
    for (int i = primeiro_multiplo; i <= fim; i += multiplo) {
        printf("%d é múltiplo de %d\n", i, multiplo);
    }

    return 0;
}
