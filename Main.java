public class Main {
    public static void main(String[] args) {

        Veiculo v1 = new Carro("Toyota", "Corolla", 2020, 4);
        Veiculo v2 = new Moto("Yamaha", "MT-07", 2021, true);
        Veiculo v3 = new Caminhao("Volvo", "FH", 2018, 25000.0);

        if (v1 instanceof Carro) {
            ((Carro) v1).ligarArCondicionado();
        }
        if (v2 instanceof Moto) {
            ((Moto) v2).empinar();
        }
        if (v3 instanceof Caminhao) {
            ((Caminhao) v3).descarregar();
        }

        testarMovimento(v1);
        testarMovimento(v2);
        testarMovimento(v3);
    }


    public static void testarMovimento(Veiculo v) {
        v.mover(); 
    }
}
