public class ImpressoraAdapter implements NovaImpressora {
    public ImpressoraAntiga impressoraAntiga;

    public ImpressoraAdapter(ImpressoraAntiga impressora) {
        this.impressoraAntiga = impressora;
    }

    @Override
    public void imprimirDocumento(String doc) {
        System.out.println("Adaptando requisição do novo sistema para a impressora antiga...");
        this.impressoraAntiga.printar(doc);
    }
}
