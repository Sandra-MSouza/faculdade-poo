public class Moto extends Veiculo {
    int cilindradas;
    boolean partidaEletrica;

    public Moto(String modelo, int ano, int cilindradas, boolean partidaEletrica) {
        super(modelo, ano);
        this.cilindradas = cilindradas;
        this.partidaEletrica = partidaEletrica;
    }

    public void empinar() {
        System.out.println("A moto está empinando!");
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("Moto: " + modelo + ", Ano: " + ano +
                ", Cilindradas: " + cilindradas +
                ", Partida elétrica: " + partidaEletrica);
    }
}