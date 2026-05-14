public class ContaCorrente extends ContaBancaria {
    public ContaCorrente(String numeroConta, double saldo) {
        super(numeroConta, saldo);
    }

    @Override
    public void aplicarJuros() {
        saldo += saldo * 0.15;  // 15%
    }
}
