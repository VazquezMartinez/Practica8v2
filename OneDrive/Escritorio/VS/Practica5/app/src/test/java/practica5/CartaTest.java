package practica5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CartaTest {

    @Test
    void testCartaNumerica() {
        Carta carta = new Carta(7, Figura.CORAZONES);
        assertEquals("7 de CORAZONES", carta.toString());
    }

    @Test
    void testCartaEspeciales() {
        assertEquals("A de PICAS", new Carta(1, Figura.PICAS).toString());
        assertEquals("J de TREBOLES", new Carta(11, Figura.TREBOLES).toString());
        assertEquals("Q de DIAMANTES", new Carta(12, Figura.DIAMANTES).toString());
        assertEquals("K de CORAZONES", new Carta(13, Figura.CORAZONES).toString());
    }
}