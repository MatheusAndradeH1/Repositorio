public class AcessoVetor {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};

        try {
            System.out.println(numeros[3]); // Acessando um índice fora do limite
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Índice fora do limite do array.");
        }
    }
}
