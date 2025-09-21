public class Main {
    public static void main(String[] args) {
        
        Carro carro1 = new Carro("Mercedes", "AMG ONE", 2017);
        Carro carro2 = new Carro("Aston Martin", "Valkyrie", 2021);

        System.out.println("Informações do carro 1:");
        carro1.mostrarInfo();
        System.out.println();

        System.out.println("Informações do carro 2:");
        carro2.mostrarInfo();
        System.out.println();

        carro1.setMarca("Mercedes");
        carro1.setModelo("Valkyrie");
        carro1.setAno(2022);

        System.out.println("Informações do carro 1 após alterações:");
        carro1.mostrarInfo();
        System.out.println();

        carro1.ligar();
        carro2.ligar();
    }
}
