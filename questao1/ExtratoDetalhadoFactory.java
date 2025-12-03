public class ExtratoDetalhadoFactory extends ExtratoFactory {
@Override
protected Extrato criarExtrato() {
return new ExtratoDetalhado();
}
}
