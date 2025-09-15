public class ComputadorBuilder {
    String cpu;
    String gpu;
    String ram;
    String ssd;
    String placaMae;
    String cooler;

    public ComputadorBuilder cpu(String cpu) {
        this.cpu = cpu;
        return this;
    }

    public ComputadorBuilder gpu(String gpu) {
        this.gpu = gpu;
        return this;
    }

    public ComputadorBuilder ram(String ram) {
        this.ram = ram;
        return this;
    }

    public ComputadorBuilder ssd(String ssd) {
        this.ssd = ssd;
        return this;
    }

    public ComputadorBuilder placaMae(String placaMae) {
        this.placaMae = placaMae;
        return this;
    }

    public ComputadorBuilder cooler(String cooler) {
        this.cooler = cooler;
        return this;
    }

    public Computador build() {
        return new Computador(this);
    }
}
