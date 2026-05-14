public class Pessoa {
    String nome;
    int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String cumprimentar() {
        return "Olá! Meu nome é " + nome + " e tenho " + idade + " anos.";
    }
}
