package practica7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DispositivoElectronicoTest {

    @Test
    void testEncender() {
        DispositivoElectronico d = new DispositivoElectronico("D1", "Intel", 10, false);

        d.encender();

        assertTrue(d.encendido);
    }

    @Test
    void testApagar() {
        DispositivoElectronico d = new DispositivoElectronico("D2", "AMD", 8, true);

        d.apagar();

        assertFalse(d.encendido);
    }

    @Test
    void testObtenerEstado() {
        DispositivoElectronico d = new DispositivoElectronico("D3", "Sony", 5, true);

        String estado = d.obtenerEstado();

        assertTrue(estado.contains("D3"));
        assertTrue(estado.contains("Sony"));
        assertTrue(estado.contains("Encendido"));
    }
}