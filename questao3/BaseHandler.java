package questao3;

public abstract class BaseHandler implements Handler {
    protected Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    protected boolean validarProximo(String documento) {
        if (next == null) return true;
        return next.validar(documento);
    }
}

