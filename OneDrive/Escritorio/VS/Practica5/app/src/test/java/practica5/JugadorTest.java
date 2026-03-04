package practica5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JugadorTest {

    private Jugador jugador;

    @BeforeEach
    void setUp() {
        jugador = new Jugador("P1");
    }

    @Test
    void testRecibirCarta() {
        jugador.recibirCarta(new Carta(10, Figura.PICAS));
        assertTrue(jugador.toString().contains("10 de PICAS"));
    }

    @Test
    void testDescartarCartaValida() {
        Carta carta = new Carta(5, Figura.CORAZONES);
        jugador.recibirCarta(carta);

        Carta descartada = jugador.descartarCarta(0);
        assertEquals(carta, descartada);
    }

    @Test
    void testDescartarCartaInvalida() {
        assertNull(jugador.descartarCarta(3));
    }
}