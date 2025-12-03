package questao3;

public interface Handler {
    void setNext(Handler next);
    boolean validar(String documento);
}

