public class Carro extends Veiculo {
    private int portas;

    public Carro(String marca, String modelo, int ano, int portas) {
        super(marca, modelo, ano);
        this.portas = portas;
    }

    @Override
    public void mover() {
        System.out.println("O carro está rodando na estrada!");
    }

    public void ligarArCondicionado() {
        System.out.println("Ar-condicionado ligado no carro.");
    }
}
