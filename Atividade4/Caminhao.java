public class Caminhao extends Veiculo {
    private double capacidadeCarga; // em toneladas
    private int eixos;

    public Caminhao(String marca, String modelo, int ano, String cor, double preco,
                    double capacidadeCarga, int eixos) {
        super(marca, modelo, ano, cor, preco);
        this.capacidadeCarga = capacidadeCarga;
        this.eixos = eixos;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public int getEixos() {
        return eixos;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public void setEixos(int eixos) {
        this.eixos = eixos;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Capacidade de carga: " + capacidadeCarga + " t");
        System.out.println("Eixos: " + eixos);
    }

    public void carregar(double toneladas) {
        System.out.println("Carregando " + toneladas + " toneladas...");
    }
}
