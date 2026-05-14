public class TesteConversor {
    public static void main(String[] args) {
        try {
            System.out.println(ConversorTemperatura.converterCelsiusParaFahrenheit(-300));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

