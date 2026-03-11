package practica5;

/**
 * Esta clase representa un mazo de cartas.
 * Autor: IAVM
 * Version: 1.0
  */

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {

    private ArrayList<Carta> cartas;
    private ArrayList<Carta> pilaNoRepartidas;

    public Mazo() {
        cartas = new ArrayList<>();
        pilaNoRepartidas = new ArrayList<>();
        inicializarMazo();
    }

    public void inicializarMazo() {
        cartas.clear();
        pilaNoRepartidas.clear();

        for (Figura figura : Figura.values()) {
            for (Integer valor = 1; valor <= 13; valor++) {
                cartas.add(new Carta(valor, figura));
            }
        }
    }

    public Carta sacarCarta() {
        if (cartas.isEmpty()) {
            return null;
        }
        return cartas.remove(0);
    }

    public void barajar() {
        Collections.shuffle(cartas);
    }

    public void repartir(int cartasPorJugador, Jugador[] jugadores) {
        for (int i = 0; i < cartasPorJugador; i++) {
            for (Jugador jugador : jugadores) {
                Carta carta = sacarCarta();
                if (carta != null) {
                    jugador.recibirCarta(carta);
                }
            }
        }
    }

    public void agregarCartaNoRepartida(Carta carta) {
        if (carta != null) {
            pilaNoRepartidas.add(carta);
        }
    }

    public void regresarCartasAlMazo() {
        cartas.addAll(pilaNoRepartidas);
        pilaNoRepartidas.clear();
    }

    public int cartasRestantes() {
        return cartas.size();
    }

    @Override
    public String toString() {
        String resultado = "Cartas en el mazo:\n";
        for (Carta c : cartas) {
            resultado += c + "\n";
        }
        return resultado;
    }
}
