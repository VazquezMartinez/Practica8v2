package practica7;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SensorPresionTest {
    @Test
    void testLeerValor() {
        SensorPresion s = new SensorPresion("P1", "Bosch", 5);

        double valor = s.leerValor();

        assertTrue(valor >= 900.0 && valor <= 1100.0);
    }
}
