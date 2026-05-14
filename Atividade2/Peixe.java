public class Peixe extends Animal {
    String tipoAgua;

    public Peixe(String nome, int idade, String tipoAgua) {
        super(nome, idade);
        this.tipoAgua = tipoAgua;
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " não emite som audível.");
    }
}
