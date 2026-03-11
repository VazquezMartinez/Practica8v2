package practica5;

public class Visualizar {

    public static void carta(Carta c, Posicion p) {

        System.out.println("Mostrando carta en:");
        System.out.println("X: " + p.getX());
        System.out.println("Y: " + p.getY());

        System.out.println("Carta: " + c);
    }

}
