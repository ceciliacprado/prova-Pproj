package questao4;

public interface Handler {
    void setNext(Handler next);
    boolean validar(String documento);
}

