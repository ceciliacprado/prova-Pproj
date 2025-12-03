package questao5;

public class AuditLogger {

    private static volatile AuditLogger instance;

    private AuditLogger() {
        System.out.println("Inicializando módulo de auditoria...");
    }

    public static AuditLogger getInstance() {
        if (instance == null) {
            synchronized (AuditLogger.class) {
                if (instance == null) {
                    instance = new AuditLogger();
                }
            }
        }
        return instance;
    }

    public void registrarAcesso(String usuario, String tipoOperacao, String horario) {

        System.out.println("[LOG LOCAL] Usuário: " + usuario +
                " | Operação: " + tipoOperacao +
                " | Horário: " + horario);

        System.out.println("[ENVIO SERVIDOR] Registro enviado ao servidor externo.");
    }
}

