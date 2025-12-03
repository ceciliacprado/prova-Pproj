package questao3;

public class ConteudoSensivelHandler extends BaseHandler {
    @Override
    public boolean validar(String documento) {
        System.out.println("Validando conteúdo sensível...");

        if (documento.contains("SENSIVEL")) {
            System.out.println("❌ Conteúdo sensível detectado!");
            return false;
        }

        return validarProximo(documento);
    }
}

