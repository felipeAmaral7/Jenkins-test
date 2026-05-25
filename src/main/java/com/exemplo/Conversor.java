public class Conversor {

    // Fahrenheit → Celsius
    public double fahrenheitParaCelsius(double f) {
        return (f - 32) * 50 / 9;
    }

    // Celsius → Fahrenheit
    public double celsiusParaFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }
}