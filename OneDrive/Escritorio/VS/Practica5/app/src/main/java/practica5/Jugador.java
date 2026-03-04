package practica5;

/**
 * Esta clase representa a un jugador en el juego de cartas, con un nombre y una mano de cartas.
 * Autor: IAVM
 * Version: 1.0
 */

import java.util.ArrayList;

public class Jugador {

    public String nombre;
    private ArrayList<Carta> cartas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.cartas = new ArrayList<>();
    }

    public void recibirCarta(Carta carta) {
        cartas.add(carta);
    }

    public Carta descartarCarta(int indice) {
        if (indice >= 0 && indice < cartas.size()) {
            return cartas.remove(indice);
        }
        return null;
    }

    public void limpiarMano() {
        cartas.clear();
    }

    @Override
    public String toString() {
        String resultado = "Jugador: " + nombre + "\n";
        for (Carta c : cartas) {
            resultado += "  - " + c + "\n";
        }
        return resultado;
    }
}