package questao4;

public class Main {
    public static void main(String[] args) {

        Handler h1 = new FormatacaoHandler();
        Handler h2 = new ConteudoSensivelHandler();
        Handler h3 = new DireitosAutoraisHandler();
        Handler h4 = new LegalHandler();

        h1.setNext(h2);
        h2.setNext(h3);
        h3.setNext(h4);

        // Documento de teste
        String documento = "FORMATO_OK COPYRIGHT_OK LEGAL_OK";

        System.out.println("\nIniciando validação do documento\n");

        boolean aprovado = h1.validar(documento);

        if (aprovado)
            System.out.println("\n✅ Documento aprovado para publicação!");
        else
            System.out.println("\n❌ Documento rejeitado!");
    }
}

