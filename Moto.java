public class Moto extends Veiculo {
    private boolean temCarenagem;

    public Moto(String marca, String modelo, int ano, boolean temCarenagem) {
        super(marca, modelo, ano);
        this.temCarenagem = temCarenagem;
    }

    @Override
    public void mover() {
        System.out.println("A moto está acelerando pelas ruas!");
    }

    public void empinar() {
        System.out.println("A moto está empinando!");
    }
}
