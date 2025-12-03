public class ExtratoSimplificadoFactory extends ExtratoFactory {
@Override
protected Extrato criarExtrato() {
return new ExtratoSimplificado();
}
}
