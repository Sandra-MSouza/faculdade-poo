public class DivisaoInteira {

    public static int dividir(int a, int b) throws DivisaoInteiraInvalidaException {

        if (b == 0) {
            throw new DivisaoInteiraInvalidaException("Divisão por zero não permitida.");
        }

        if (a % b != 0) {
            throw new DivisaoInteiraInvalidaException("A divisão não é exata: sobra resto.");
        }

        return a / b;
    }
}
