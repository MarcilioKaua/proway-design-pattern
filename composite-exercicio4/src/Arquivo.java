public class Arquivo implements ItemSistema {
    private String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    public void exibir() {
        System.out.println(nome);
    }
}
