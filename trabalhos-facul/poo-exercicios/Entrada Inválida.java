import java.util.Scanner;

public class EntradaInvalida {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");

        try {
            int numero = Integer.parseInt(scanner.nextLine());
            System.out.println("Você digitou: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada não é um número inteiro válido.");
        } finally {
            scanner.close();
        }
    }
}
