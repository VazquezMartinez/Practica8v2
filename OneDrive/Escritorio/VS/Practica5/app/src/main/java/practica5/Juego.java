package practica5;

/**
 * Esta clase representa el juego de cartas, tambien se representa como el main del programa.
 * Autor: IAVM
 * Version: 1.0
 */

public class Juego {

    public static void main(String[] args) {

        Mazo mazo = new Mazo();

        System.out.println("=== PRIMERAS 5 CARTAS ===");

        Carta[] primerasCinco = new Carta[5];

        for (int i = 0; i < 5; i++) {
            primerasCinco[i] = mazo.sacarCarta();
            System.out.println(primerasCinco[i]);
        }

        for (Carta carta : primerasCinco) {
            mazo.agregarCartaNoRepartida(carta);
        }
        mazo.regresarCartasAlMazo();

        mazo.barajar();

        Jugador j1 = new Jugador("P1");
        Jugador j2 = new Jugador("P2");
        Jugador j3 = new Jugador("P3");

        Jugador[] jugadores = { j1, j2, j3 };

        mazo.repartir(5, jugadores);

        System.out.println("\n=== Cartas de Jugadores ===");
        for (Jugador j : jugadores) {
            System.out.println(j);
        }

        System.out.println("=== ESTADO FINAL DEL MAZO ===");
        System.out.println("Cartas restantes en el mazo: " + mazo.cartasRestantes());

        Carta carta1 = new Carta(1, Figura.CORAZONES);

        Visualizar.carta(carta1, new Posicion (50,50));
    }
}