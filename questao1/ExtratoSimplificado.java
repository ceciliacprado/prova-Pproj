public class ExtratoSimplificado implements Extrato {
@Override
public void coletarDados() {
System.out.println("Coletando dados basicos das transacoes...");
}


@Override
public void calcularSaldo() {
System.out.println("Calculando saldo de forma simplificada...");
}


@Override
public void formatar() {
System.out.println("Formatando extrato simplificado.\n");
}
}
