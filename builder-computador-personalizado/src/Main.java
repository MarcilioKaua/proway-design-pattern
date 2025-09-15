public class Main {
    public static void main(String[] args) {
        Computador computadorGamer = new ComputadorBuilder()
                .cpu("Intel i9")
                .gpu("RTX 4080")
                .ram("32GB DDR5")
                .ssd("1TB NVMe")
                .placaMae("Asus ROG")
                .cooler("Water Cooler Corsair")
                .build();

        Computador computadorEscritorio = new ComputadorBuilder()
                .cpu("Intel i3")
                .ram("4GB DDR3")
                .ssd("256GB SATA")
                .build();

        System.out.println(computadorGamer);
        System.out.println(computadorEscritorio);
    }
}