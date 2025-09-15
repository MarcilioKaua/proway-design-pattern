public class MissaoSimples implements Missao {
    public String descricao;
    public double recompensa;

    public MissaoSimples(String descricao, double recompensa) {
        this.descricao = descricao;
        this.recompensa = recompensa;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public double getRecompensa() {
        return this.recompensa;
    }
}
