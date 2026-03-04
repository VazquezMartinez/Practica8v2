package practica5;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class JuegoTest {

    @Test
    void testMainNoLanzaExcepciones() {

        PrintStream originalOut = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida));

        assertDoesNotThrow(() -> {
            Juego.main(new String[]{});
        });

        System.setOut(originalOut);

        String resultado = salida.toString();
        assertTrue(resultado.contains("PRIMERAS 5 CARTAS"));
        assertTrue(resultado.contains("ESTADO FINAL DEL MAZO"));
    }
}
