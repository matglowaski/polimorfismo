public class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;


    public Veiculo() {
        this.marca = "Desconhecida";
        this.modelo = "Genérico";
        this.ano = 0;
    }


    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }


    public void exibirInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + ano);
    }


    public void mover() {
        System.out.println("O veículo está se movendo...");
    }
}
