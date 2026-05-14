public class Calculadora {

    public static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Erro: não é possível dividir por zero.");
        }
        return a / b;
    }
}
