package practica4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PeliculaTest {

    private Pelicula pelicula;

    @BeforeEach
    void setUp() {
        pelicula = new Pelicula(
                "Matrix",
                "Hermanas Wachowski",
                1999,
                "Ciencia Ficción",
                136
        );
    }

    @Test
    void testGetTitulo() {
        assertEquals("Matrix", pelicula.getTitulo());
    }

    @Test
    void testGetInformacion() {
        String esperado =
                "Titulo: Matrix\n" +
                "Director: Hermanas Wachowski\n" +
                "Anio de estreno: 1999\n" +
                "Genero: Ciencia Ficción\n" +
                "Duracion: 136 minutos";

        assertEquals(esperado, pelicula.getInformacion());
    }

    @Test
    void testEsClasicaTrue() {
        Pelicula clasica = new Pelicula(
                "Casablanca",
                "Michael Curtiz",
                1942,
                "Romance",
                102
        );

        assertTrue(clasica.esClasica());
    }

    @Test
    void testEsClasicaFalse() {
        Pelicula reciente = new Pelicula(
                "Dune",
                "Denis Villeneuve",
                2021,
                "Ciencia Ficción",
                155
        );

        assertFalse(reciente.esClasica());
    }

    @Test
    void testToString() {
        assertEquals(pelicula.getInformacion(), pelicula.toString());
    }
}
