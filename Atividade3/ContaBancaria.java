public class ContaBancaria {

    public void transferir(double valor) throws TransferenciaInvalidaException {
        if (valor <= 0) {
            throw new TransferenciaInvalidaException("Valor da transferência deve ser maior que zero.");
        }

        System.out.println("Transferência realizada: " + valor);
    }
}

