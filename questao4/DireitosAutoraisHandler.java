package questao4;

public class DireitosAutoraisHandler extends BaseHandler {
    @Override
    public boolean validar(String documento) {
        System.out.println("Confirmando direitos autorais...");

        if (!documento.contains("COPYRIGHT_OK")) {
            System.out.println("❌ Falha nos direitos autorais!");
            return false;
        }

        return validarProximo(documento);
    }
}

