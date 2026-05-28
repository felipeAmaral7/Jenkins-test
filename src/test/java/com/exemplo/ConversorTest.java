import org.junit.Test;
import static org.junit.Assert.*;

public class ConversorTest {

    Conversor conv = new Conversor();

    @Test
    public void testFahrenheitParaCelsius() {
        assertEquals(100.0, conv.fahrenheitParaCelsius(212), 0.01);
        assertEquals(0.0,   conv.fahrenheitParaCelsius(32),  0.01);
    }

    // @Test
    // public void testCelsiusParaFahrenheit() {
    //     assertEquals(212.0, conv.celsiusParaFahrenheit(100), 0.01);
    //     assertEquals(32.0,  conv.celsiusParaFahrenheit(0),   0.01);
    // }
}