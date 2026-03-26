package practica8;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class UtileriaTest {

    @Test
    void testGetDescripcion() {
        Utileria u = new Utileria("Poción", "cura", 0, 0);

        assertEquals("cura", u.getDescripcion());
    }

    @Test
    void testGetNombre() {
        Utileria u = new Utileria("Poción", "cura", 0, 0);

        assertEquals("Poción", u.getNombre());
    }

    @Test
    void testGetPosicionX() {
        Utileria u = new Utileria("Poción", "cura", 2, 0);

        assertEquals(2, u.getPosicionX());
    }

    @Test
    void testGetPosicionY() {
        Utileria u = new Utileria("Poción", "cura", 0, 3);

        assertEquals(3, u.getPosicionY());
    }

    @Test
    void testMover() {
        Utileria u = new Utileria("Poción", "cura", 0, 0);

        u.mover("arriba", 2);

        assertEquals(2, u.getPosicionY());
    }

    @Test
    void testUsar() {
        Utileria u = new Utileria("Poción", "cura", 0, 0);

        assertDoesNotThrow(() -> u.usar());
    }
}