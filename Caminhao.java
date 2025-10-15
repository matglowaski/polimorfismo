
public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String marca, String modelo, int ano, double capacidadeCarga) {
        super(marca, modelo, ano);
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public void mover() {
        System.out.println("O caminhão está transportando carga!");
    }

    public void descarregar() {
        System.out.println("Caminhão descarregando a carga...");
    }
}

