package questao4;

public class FormatacaoHandler extends BaseHandler {
    @Override
    public boolean validar(String documento) {
        System.out.println("Verificando formatação...");

        if (!documento.contains("FORMATO_OK")) {
            System.out.println("❌ Falha na formatação!");
            return false;
        }

        return validarProximo(documento);
    }
}

