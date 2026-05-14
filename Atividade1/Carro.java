public class Carro {
    String marca;
    String modelo;
    int ano;
    boolean ligado = false;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("Carro ligado!");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println("Carro desligado!");
        }
    }

    public void acelerar() {
        if (ligado) {
            System.out.println("Acelerando...");
        } else {
            System.out.println("O carro está desligado.");
        }
    }
}
