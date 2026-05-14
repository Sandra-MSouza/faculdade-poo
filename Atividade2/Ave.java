public class Ave extends Animal {
    double envergaduraAsas;

    public Ave(String nome, int idade, double envergaduraAsas) {
        super(nome, idade);
        this.envergaduraAsas = envergaduraAsas;
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está cantando!");
    }
}
