public class TomadaAdapter implements TomadaBrasileira {
    private Secador secador;

    public TomadaAdapter(Secador secador) {
        this.secador = secador;
    }

    @Override
    public void ligarNaTomada() {
        System.out.println("Usando adaptador para encaixar plug na tomada brasileira...");
        secador.plug();
    }
}
