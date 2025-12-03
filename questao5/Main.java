package questao5;

public class Main {
    public static void main(String[] args) {

        AuditLogger logger1 = AuditLogger.getInstance();
        AuditLogger logger2 = AuditLogger.getInstance();

        System.out.println("logger1 == logger2 ? " + (logger1 == logger2));

        logger1.registrarAcesso("Dr. Carlos", "Consulta Prontuário", "14:30");
        logger2.registrarAcesso("Paciente Ana", "Visualização", "14:35");
    }
}

