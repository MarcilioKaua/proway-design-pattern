public class Soldado implements Unidade {
    private String nome;
    private int poderAtaque;

    public Soldado(String nome, int poderAtaque) {
        this.nome = nome;
        this.poderAtaque = poderAtaque;
    }

    @Override
    public int getPoderAtaque() {
        return this.poderAtaque;
    }

    @Override
    public void exibir() {
        System.out.println("- Soldado " + nome + " (Poder: " + poderAtaque + ")");
    }
}
