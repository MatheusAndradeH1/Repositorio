import java.io.FileWriter;
import java.io.IOException;

public class LimpezaRecursos {
    public static void main(String[] args) {
        // Try-with-resources para garantir que o arquivo seja fechado
        try (FileWriter writer = new FileWriter("exemplo.txt")) {
            writer.write("Gravando um conteúdo no arquivo...");
            System.out.println("Conteúdo gravado com sucesso.");
        } catch (IOException e) {
            System.out.println("Erro ao gravar no arquivo: " + e.getMessage());
        }
    }
}
