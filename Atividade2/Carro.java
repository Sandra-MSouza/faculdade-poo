public class Carro extends Veiculo {
    int portas;
    String combustivel;

    public Carro(String modelo, int ano, int portas, String combustivel) {
        super(modelo, ano);
        this.portas = portas;
        this.combustivel = combustivel;
    }

    public void abrirPortaMala() {
        System.out.println("Abrindo porta-malas...");
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("Carro: " + modelo + ", Ano: " + ano +
                ", Portas: " + portas + ", Combustível: " + combustivel);
    }
}
