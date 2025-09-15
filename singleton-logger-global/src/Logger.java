import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static Logger logger;

    private List<String> logs;

    private Logger() {
        logs = new ArrayList<>();
    }

    public static Logger getInstancia() {
        if (logger == null) {
            logger = new Logger();
        }
        return logger;
    }

    public void adicionarLog(String mensagem) {
        logs.add(mensagem);
    }

    public void imprimirLogs() {
        System.out.println("-------- LOGS DO SISTEMA --------");
        for (String log : logs) {
            System.out.println(log);
        }
        System.out.println("------------------------------------");
    }
}
