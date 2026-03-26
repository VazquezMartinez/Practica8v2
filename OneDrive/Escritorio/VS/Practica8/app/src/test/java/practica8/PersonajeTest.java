package practica8;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonajeTest {

    @Test
    void testDestruye() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        p.recibirDanio(100);

        assertTrue(p.getVida() <= 0);
    }

    @Test
    void testGetNombre() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        assertEquals("Heroe", p.getNombre());
    }

    @Test
    void testGetPosicionX() {
        Personaje p = new Personaje("Heroe", 100, 5, 0);

        assertEquals(5, p.getPosicionX());
    }

    @Test
    void testGetPosicionY() {
        Personaje p = new Personaje("Heroe", 100, 0, 6);

        assertEquals(6, p.getPosicionY());
    }

    @Test
    void testGetVida() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        assertEquals(100, p.getVida());
    }

    @Test
    void testMover() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        p.mover("derecha", 4);

        assertEquals(4, p.getPosicionX());
    }

    @Test
    void testRecibirDaño() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        p.recibirDanio(20);

        assertEquals(80, p.getVida());
    }

    @Test
    void testSetPosicion() {
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        p.setPosicion(3, 3);

        assertEquals(3, p.getPosicionX());
        assertEquals(3, p.getPosicionY());
    }
}