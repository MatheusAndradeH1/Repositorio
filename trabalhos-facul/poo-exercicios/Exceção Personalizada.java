class MyCustomException extends Exception {
    public MyCustomException(String mensagem) {
        super(mensagem);
    }
}

public class ExcecaoPersonalizada {
    public static void main(String[] args) {
        try {
            throw new MyCustomException("Esta é uma exceção personalizada.");
        } catch (MyCustomException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
