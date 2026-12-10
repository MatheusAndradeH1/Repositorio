public class PropagacaoExcecao {
    public static void main(String[] args) {
        try {
            metodoA();
        } catch (Exception e) {
            System.out.println("Erro propagado: " + e.getMessage());
        }
    }

    public static void metodoA() throws Exception {
        metodoB();
    }

    public static void metodoB() throws Exception {
        throw new Exception("Erro no método B.");
    }
}
