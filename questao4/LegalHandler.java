package questao4;

public class LegalHandler extends BaseHandler {
    @Override
    public boolean validar(String documento) {
        System.out.println("Validando departamento legal...");

        if (!documento.contains("LEGAL_OK")) {
            System.out.println("❌ Reprovado pelo departamento legal!");
            return false;
        }

        return validarProximo(documento);
    }
}

