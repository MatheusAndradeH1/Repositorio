import java.util.Scanner;

public class DivisaoPorZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o numerador: ");
        double numerador = scanner.nextDouble();
        System.out.print("Digite o denominador: ");
        double denominador = scanner.nextDouble();

        try {
            double resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero não é permitida.");
        } finally {
            scanner.close();
        }
    }
}
