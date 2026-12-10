public class MultiploCaptura {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        try {
            int resultado = 10 / 0; // Erro de divisão
            System.out.println(numeros[5]); // Erro de índice
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Índice fora do limite do array.");
        }
    }
}
