public class Main {
    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato();

        Time t1 = new Time("Dragões");
        Time t2 = new Time("Falcões");
        Time t3 = new Time("Lobos");

        campeonato.inscreverTime(t1);
        campeonato.inscreverTime(t2);
        campeonato.inscreverTime(t3);

        campeonato.marcarPartida("Dragões vs Falcões - 20/09");
        campeonato.publicarResultado("Dragões 2 x 1 Falcões");

        campeonato.removerTime(t2);

        campeonato.marcarPartida("Lobos vs Dragões - 27/09");
    }
}