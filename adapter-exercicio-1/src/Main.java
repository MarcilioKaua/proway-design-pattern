public class Main {
    public static void main(String[] args) {
        Secador secadorAmericano = new SecadorAmericano();
        TomadaBrasileira tomadaBrasileira = new TomadaAdapter(secadorAmericano);
        tomadaBrasileira.ligarNaTomada();;
    }
}