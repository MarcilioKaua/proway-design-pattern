public class MissaoHardcore extends MissaoDecorator {
    public MissaoHardcore(Missao missao) {
        super(missao);
    }

    @Override
    public String getDescricao() {
        return missao.getDescricao() + " [Modo Hardcore]";
    }

    @Override
    public double getRecompensa() {
        return missao.getRecompensa() * 1.50;
    }
}
