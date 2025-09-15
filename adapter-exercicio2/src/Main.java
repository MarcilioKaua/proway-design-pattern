public class Main {
    public static void main(String[] args) {
        ImpressoraAntiga impressoraAntiga = new ImpressoraAntiga();
        NovaImpressora novaImpressora = new ImpressoraAdapter(impressoraAntiga);
        novaImpressora.imprimirDocumento("Documento de Ralatório Geral");
    }
}