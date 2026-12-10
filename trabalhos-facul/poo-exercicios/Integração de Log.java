import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogExcecao {
    private static final Logger logger = Logger.getLogger(LogExcecao.class.getName());

    public static void main(String[] args) {
        try {
            // Configurando o Logger para registrar em um arquivo
            FileHandler fileHandler = new FileHandler("app.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

            // Simulando uma exceção
            int resultado = 10 / 0;

        } catch (ArithmeticException e) {
            logger.severe("Erro de divisão por zero: " + e.getMessage());
        } catch (IOException e) {
            logger.severe("Erro ao configurar o arquivo de log: " + e.getMessage());
        }
    }
}
