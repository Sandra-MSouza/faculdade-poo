import java.time.LocalDateTime;
import java.text.DecimalFormat;

public class Venda {
    private Veiculo veiculo;
    private Pessoa comprador;
    private double valor; // valor de venda
    private LocalDateTime dataVenda;

    public Venda(Veiculo veiculo, Pessoa comprador, double valor, LocalDateTime dataVenda){
        this.veiculo = veiculo;
        this.comprador = comprador;
        this.valor = valor;
        this.dataVenda = dataVenda;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }
    public Pessoa getComprador() {
        return comprador;
    }
    public double getValor() {
        return valor;
    }
    public LocalDateTime getDataVenda() {
        return dataVenda;
    }
    
    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
    public void setComprador(Pessoa comprador) {
        this.comprador = comprador;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    /**
     * Calcula o lucro (ou perda) da venda usando o preço de compra
     * armazenado no veiculo (veiculo.getPreco()).
     * Lucro positivo = ganho; negativo = perda.
     */
    public double calcularLucro() {
        return this.valor - this.veiculo.getPreco();
    }

    public void exibirDetalhesVenda(){
        DecimalFormat df = new DecimalFormat("#,##0.00");
        System.out.println("Detalhes da venda");
        System.out.println("Veiculo: "+veiculo.getModelo()+ " - Ano: "+veiculo.getAno());
        System.out.println("Comprador: "+comprador.getNome()+ " contato: "+comprador.getTelefone());
        System.out.println("Valor da venda: R$"+df.format(valor));
        System.out.println("Preço de compra (base): R$"+df.format(veiculo.getPreco()));
        double lucro = calcularLucro();
        System.out.println((lucro >= 0 ? "Lucro: " : "Perda: ") + "R$" + df.format(lucro));
        System.out.println("Data da venda: "+ dataVenda);
    }
}
