import java.util.List;
import java.util.ArrayList;

public class Campeonato {
    private List<Observer> times = new ArrayList<>();

    public void inscreverTime(Observer time) {
        this.times.add(time);
        System.out.println("Inscrição Realizada Com Sucesso!");
    }

    public void removerTime(Observer time) {
        this.times.remove(time);
        System.out.println("Time Removido Com Sucessso!");
    }

    private void notificarTimes(String mensagem) {
        for (Observer time: times) {
            time.receberNotificacao(mensagem);
        }
    }

    public void marcarPartida(String partida) {
        notificarTimes("Nova partida marcada: " + partida);
    }

    public void publicarResultado(String resultado) {
        notificarTimes("Resultado publicado: " + resultado);
    }
}
