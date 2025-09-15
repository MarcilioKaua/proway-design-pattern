public class MissaoRestricaoTempo extends MissaoDecorator {
    public MissaoRestricaoTempo(Missao missao) {
        super(missao);
    }

    @Override
    public String getDescricao() {
        return missao.getDescricao() + " [Com Restrição de Tempo]";
    }

    @Override
    public double getRecompensa() {
        return missao.getRecompensa() * 1.20;
    }
}
