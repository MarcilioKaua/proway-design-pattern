public class Time implements Observer {
    private String nome;

    public Time(String nome) {
        this.nome = nome;
    }

    @Override
    public void receberNotificacao(String mensagem) {
        System.out.println("Time " + nome + " recebeu notificação: " + mensagem);
    }
}
