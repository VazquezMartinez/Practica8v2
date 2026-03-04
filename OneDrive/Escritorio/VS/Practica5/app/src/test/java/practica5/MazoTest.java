package practica5;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MazoTest {

    private Mazo mazo;

    @BeforeEach
    void setUp() {
        mazo = new Mazo();
    }

    @Test
    void testMazoInicialTiene52Cartas() {
        assertEquals(52, mazo.cartasRestantes());
    }

    @Test
    void testSacarCincoCartasYRegresarlas() {
        Carta[] cartas = new Carta[5];

        for (int i = 0; i < 5; i++) {
            cartas[i] = mazo.sacarCarta();
        }

        assertEquals(47, mazo.cartasRestantes());

        for (Carta c : cartas) {
            mazo.agregarCartaNoRepartida(c);
        }

        mazo.regresarCartasAlMazo();

        assertEquals(52, mazo.cartasRestantes());
    }

    @Test
    void testRepartirTresJugadores() {
        Jugador[] jugadores = {
            new Jugador("A"),
            new Jugador("B"),
            new Jugador("C")
        };

        mazo.barajar();
        mazo.repartir(5, jugadores);

        assertEquals(37, mazo.cartasRestantes());
    }

    @Test
    void testFlujoCompletoSolicitado() {
        Carta[] primeras = new Carta[5];
        for (int i = 0; i < 5; i++) {
            primeras[i] = mazo.sacarCarta();
        }

        for (Carta c : primeras) {
            mazo.agregarCartaNoRepartida(c);
        }
        mazo.regresarCartasAlMazo();

        mazo.barajar();

        Jugador[] jugadores = {
            new Jugador("P1"),
            new Jugador("P2"),
            new Jugador("P3")
        };

        mazo.repartir(5, jugadores);

        assertEquals(37, mazo.cartasRestantes());
    }
}
