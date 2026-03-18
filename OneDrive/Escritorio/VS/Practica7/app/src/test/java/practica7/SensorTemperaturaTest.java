package practica7;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SensorTemperaturaTest {
    @Test
    void testLeerValor() {
        SensorTemperatura s = new SensorTemperatura("T1", "Intel", 5);

        double valor = s.leerValor();

        assertTrue(valor >= 20.0 && valor <= 35.0);
    }
}
