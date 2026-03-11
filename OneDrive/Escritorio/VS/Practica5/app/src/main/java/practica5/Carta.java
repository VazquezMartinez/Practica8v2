package practica5;

/**
 * Esta clase representa una carta de juego con un valor y un tipo.
 * Autor: IAVM
 * Version: 1.0
 */

public class Carta {

    private int valor;
    private Figura tipo;

    public Carta(Integer valor, Figura tipo) {
        this.valor = valor;
        this.tipo = tipo;
    }

    public int getValor() {
        return valor;
    }

    public Figura getTipo() {
        return tipo;
    }

    private String valorComoTexto() {
        switch (valor) {
            case 1: 
                return "A";
            case 11: 
                return "J";
            case 12: 
                return "Q";
            case 13: 
                return "K";
            default: 
                return String.valueOf(valor);
        }
    }

    @Override
    public String toString() {
        return valorComoTexto() + " de " + tipo;
    }
}