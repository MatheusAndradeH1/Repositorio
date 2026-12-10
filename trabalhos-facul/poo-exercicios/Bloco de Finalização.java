public class BlocoFinalizacao {
    public static void main(String[] args) {
        try {
            System.out.println("Executando código normalmente.");
            throw new RuntimeException("Um erro ocorreu.");
        } catch (Exception e) {
            System.out.println("Capturada exceção: " + e.getMessage());
        } finally {
            System.out.println("Este bloco sempre será executado.");
        }
    }
}
