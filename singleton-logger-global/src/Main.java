public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstancia();

        logger.adicionarLog("Sistema iniciado");
        logger.adicionarLog("Usuário logou");
        logger.adicionarLog("Erro: conexão falhou");

        logger.imprimirLogs();
    }
}