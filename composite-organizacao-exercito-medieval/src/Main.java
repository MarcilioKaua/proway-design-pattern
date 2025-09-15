public class Main {
    public static void main(String[] args) {
        Soldado soldado1 = new Soldado("José", 10);
        Soldado soldado2 = new Soldado("Arthur", 8);
        Soldado soldado3 = new Soldado("Roberto", 6);
        Soldado soldado4 = new Soldado("Fabricio", 4);

        GrupoUnidade esquadrao1 = new GrupoUnidade("Esquadrão Alfa");
        esquadrao1.adicionar(soldado1);
        esquadrao1.adicionar(soldado2);

        GrupoUnidade esquadrao2 = new GrupoUnidade("Esquadrão Beta");
        esquadrao2.adicionar(soldado3);
        esquadrao2.adicionar(soldado4);

        GrupoUnidade batalhao = new GrupoUnidade("Batalhão de Operações");
        batalhao.adicionar(esquadrao1);
        batalhao.adicionar(esquadrao2);

        System.out.println("--------- Poder de Ataque Individual ---------");
        soldado1.exibir();

        System.out.println("\n--------- Poder de Ataque do Esquadrão ---------");
        esquadrao1.exibir();

        System.out.println("\n--------- Poder de Ataque do Batalhão ---------");
        batalhao.exibir();
    }
}