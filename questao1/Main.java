public class Main {
public static void main(String[] args) {
ExtratoFactory simplificadoFactory = new ExtratoSimplificadoFactory();
simplificadoFactory.gerarExtrato();


ExtratoFactory detalhadoFactory = new ExtratoDetalhadoFactory();
detalhadoFactory.gerarExtrato();
}
}
