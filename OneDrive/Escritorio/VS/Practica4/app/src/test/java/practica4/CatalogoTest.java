package practica4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CatalogoTest {

    private Catalogo catalogo;
    private Pelicula pelicula1;
    private Pelicula pelicula2;

    @BeforeEach
    void setUp() {
        catalogo = new Catalogo();

        pelicula1 = new Pelicula(
                "El Señor de los Anillos",
                "Peter Jackson",
                2001,
                "Fantasía",
                178
        );

        pelicula2 = new Pelicula(
                "Forrest Gump",
                "Robert Zemeckis",
                1994,
                "Drama",
                142
        );
    }

    @Test
    void testCatalogoVacio() {
        assertEquals("El catálogo está vacío.", catalogo.getPeliculas());
    }

    @Test
    void testAgregarPelicula() {
        catalogo.agregarPelicula(pelicula1);
        String resultado = catalogo.getPeliculas();

        assertTrue(resultado.contains("El Señor de los Anillos"));
    }

    @Test
    void testGetPeliculasConVariasPeliculas() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        String resultado = catalogo.getPeliculas();

        assertTrue(resultado.contains("El Señor de los Anillos"));
        assertTrue(resultado.contains("Forrest Gump"));
        assertTrue(resultado.contains("---------------------"));
    }

    @Test
    void testBuscarPeliculaExistente() {
        catalogo.agregarPelicula(pelicula1);

        String resultado = catalogo.buscarPeliculaPorTitulo("El Señor de los Anillos");

        assertTrue(resultado.contains("Peter Jackson"));
        assertTrue(resultado.contains("2001"));
    }

    @Test
    void testBuscarPeliculaCaseInsensitive() {
        catalogo.agregarPelicula(pelicula1);

        String resultado = catalogo.buscarPeliculaPorTitulo("el señor de los anillos");

        assertTrue(resultado.contains("Fantasía"));
    }

    @Test
    void testBuscarPeliculaNoExistente() {
        catalogo.agregarPelicula(pelicula1);

        String resultado = catalogo.buscarPeliculaPorTitulo("Titanic");

        assertEquals("Pelicula no encontrada", resultado);
    }
}
