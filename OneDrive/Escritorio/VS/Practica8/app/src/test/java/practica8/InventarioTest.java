package practica8;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class InventarioTest {

    @Test
    void testAgregarItem() {
        Inventario inv = new Inventario(2);

        Arma a = new Arma("Espada", 50, 1.5);
        inv.agregarItem(a);

        assertEquals(1, inv.getItems().size());
    }

    @Test
    void testEliminarItem() {
        Inventario inv = new Inventario(2);

        Arma a = new Arma("Espada", 50, 1.5);
        inv.agregarItem(a);
        inv.eliminarItem(a);

        assertEquals(0, inv.getItems().size());
    }

    @Test
    void testGetCapacidadMaxima() {
        Inventario inv = new Inventario(3);

        assertEquals(3, inv.getCapacidadMaxima());
    }

    @Test
    void testGetItems() {
        Inventario inv = new Inventario(2);

        assertNotNull(inv.getItems());
    }

    @Test
    void testListarItems() {
        Inventario inv = new Inventario(2);

        assertDoesNotThrow(() -> inv.listarItems());
    }
}