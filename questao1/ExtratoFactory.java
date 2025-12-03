public abstract class ExtratoFactory {
public Extrato gerarExtrato() {
Extrato extrato = criarExtrato(); // Factory Method
extrato.coletarDados();
extrato.calcularSaldo();
extrato.formatar();
return extrato;
}


protected abstract Extrato criarExtrato();
}
