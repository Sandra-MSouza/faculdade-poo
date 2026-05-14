public class ContaPoupanca extends ContaBancaria {
    public ContaPoupanca(String numeroConta, double saldo) {
        super(numeroConta, saldo);
    }

    @Override
    public void aplicarJuros() {
        saldo += saldo * 0.065; // 6.5%
    }
}
