public class Computador {
    private String cpu;
    private String gpu;
    private String ram;
    private String ssd;
    private String placaMae;
    private String cooler;

    protected Computador(ComputadorBuilder computadorBuilder) {
        this.cpu = computadorBuilder.cpu;
        this.gpu = computadorBuilder.gpu;
        this.ram = computadorBuilder.ram;
        this.ssd = computadorBuilder.ssd;
        this.placaMae = computadorBuilder.placaMae;
        this.cooler = computadorBuilder.cooler;
    }

    @Override
    public String toString() {
        return "Computador{" +
                "cpu='" + cpu + '\'' +
                ", gpu='" + gpu + '\'' +
                ", ram='" + ram + '\'' +
                ", ssd='" + ssd + '\'' +
                ", placaMae='" + placaMae + '\'' +
                ", cooler='" + cooler + '\'' +
                '}';
    }
}
