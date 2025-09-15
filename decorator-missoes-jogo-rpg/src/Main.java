public class Main {
    public static void main(String[] args) {
        Missao missao = new MissaoSimples("Derrotar inimigos", 1000);

        missao = new MissaoRestricaoTempo(missao);
        missao = new MissaoNoturna(missao);
        missao = new MissaoHardcore(missao);

        System.out.println("Missão:");
        System.out.println("Descrição: " + missao.getDescricao());
        System.out.println("Recompensa: " + missao.getRecompensa());
    }
}