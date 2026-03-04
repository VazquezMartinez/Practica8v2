package practica5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FiguraTest {

    @Test
    void testValoresEnum() {
        Figura[] figuras = Figura.values();

        assertEquals(4, figuras.length);
        assertEquals(Figura.CORAZONES, figuras[0]);
        assertEquals(Figura.DIAMANTES, figuras[1]);
        assertEquals(Figura.TREBOLES, figuras[2]);
        assertEquals(Figura.PICAS, figuras[3]);
    }

    @Test
    void testValueOf() {
        Figura figura = Figura.valueOf("CORAZONES");
        assertEquals(Figura.CORAZONES, figura);
    }
}
