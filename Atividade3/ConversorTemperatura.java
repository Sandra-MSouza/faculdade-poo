public class ConversorTemperatura {

    public static double converterCelsiusParaFahrenheit(double temperaturaCelsius) {
        if (temperaturaCelsius < -273.15) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto!");
        }
        return (temperaturaCelsius * 9/5) + 32;
    }
}
