public class Main {
    public static void main(String[] args) {
        Arquivo arquivoDocumento = new Arquivo("documento.txt");
        Arquivo arquivoFoto = new Arquivo("foto.png");

        Pasta pastaRaiz = new Pasta("C");

        Pasta pastaDocumentos = new Pasta("Documentos");
        pastaDocumentos.adicionar(arquivoDocumento);

        Pasta pastaMidia = new Pasta("Midia");
        pastaMidia.adicionar(arquivoFoto);

        pastaRaiz.adicionar(pastaDocumentos);
        pastaRaiz.adicionar(pastaMidia);
        pastaRaiz.exibir();
    }
}