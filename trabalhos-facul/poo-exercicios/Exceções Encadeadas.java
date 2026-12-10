public class ExcecoesEncadeadas {
    public static void main(String[] args) {
        try {
            metodoA();
        } catch (Exception e) {
            System.out.println("Capturada: " + e.getMessage());
        }
    }

    public static void metodoA() throws Exception {
        try {
            throw new NullPointerException("Erro no método A.");
        } catch (NullPointerException e) {
            throw new Exception("Erro encadeado com causa", e);
        }
    }
}
