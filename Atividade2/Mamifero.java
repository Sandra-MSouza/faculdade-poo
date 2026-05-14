public class Mamifero extends Animal {
    boolean possuiPelos;

    public Mamifero(String nome, int idade, boolean possuiPelos) {
        super(nome, idade);
        this.possuiPelos = possuiPelos;
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está produzindo som de mamífero!");
    }
}
