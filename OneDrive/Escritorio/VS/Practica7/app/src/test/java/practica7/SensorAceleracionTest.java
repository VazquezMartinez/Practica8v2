package practica7;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class SensorAceleracionTest {
    @Test
    void testLeerValor() {
        SensorAceleracion s = new SensorAceleracion("A1", "Sony", 5);

        double valor = s.leerValor();

        assertTrue(valor >= 0);
    }
}
