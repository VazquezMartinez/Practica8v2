package practica8;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NivelTest {

    @Test
    void testAgregarCheckPoint() {
        Nivel nivel = new Nivel("Bosque", 1, "Facil", new Inventario(5));
        CheckPoint cp = new CheckPoint("CP1", 5, 5);

        nivel.agregarCheckPoint(cp);

        assertEquals(1, nivel.getCheckPoints().size());
    }

    @Test
    void testAgregarElementoDinamico() {
        Nivel nivel = new Nivel("Bosque", 1, "Facil", new Inventario(5));
        Personaje p = new Personaje("Heroe", 100, 0, 0);

        nivel.agregarElementoDinamico(p);

        assertEquals(1, nivel.getElementosDinamicos().size());
    }

    @Test
    void testAgregarObstaculo() {
        Nivel nivel = new Nivel("Bosque", 1, "Facil", new Inventario(5));
        Obstaculo o = new Obstaculo("Roca", 10, 2, 2);

        nivel.agregarObstaculo(o);

        assertEquals(1, nivel.getObstaculos().size());
    }

    @Test
    void testMostrarEstado() {
        Nivel nivel = new Nivel("Bosque", 1, "Facil", new Inventario(5));

        // Solo verificamos que no lance error
        assertDoesNotThrow(() -> nivel.mostrarEstado());
    }

    @Test
    void testMoverElementosDinamicos() {
        Nivel nivel = new Nivel("Bosque", 1, "Facil", new Inventario(5));

        Personaje p = new Personaje("Heroe", 100, 0, 0);
        Utileria u = new Utileria("Poción", "cura", 0, 0);

        nivel.agregarElementoDinamico(p);
        nivel.agregarElementoDinamico(u);

        nivel.moverElementosDinamicos();

        boolean seMovioP = p.getPosicionX() != 0 || p.getPosicionY() != 0;
        boolean seMovioU = u.getPosicionX() != 0 || u.getPosicionY() != 0;

        assertTrue(seMovioP);
        assertTrue(seMovioU);
    }
}
