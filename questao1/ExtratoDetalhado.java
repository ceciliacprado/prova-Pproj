public class ExtratoDetalhado implements Extrato {
@Override
public void coletarDados() {
System.out.println("Coletando dados detalhados de transacoes, categorias e tags...");
}


@Override
public void calcularSaldo() {
System.out.println("Calculando saldo considerando categorias e classificacoes...");
}


@Override
public void formatar() {
System.out.println("Formatando extrato detalhado.\n");
}
}
