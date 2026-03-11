package practica5;

public class Visualizar {

    public static void carta(Carta c, Posicion p){

        Square carta = new Square();
        carta.changeSize(100);
        carta.moveHorizontal(p.getX());
        carta.moveVertical(p.getY());
        carta.makeVisible();

        if(c.getValor() == 1){

            Square linea = new Square();
            linea.changeSize(20);
            linea.moveHorizontal(p.getX()+40);
            linea.moveVertical(p.getY()+30);
            linea.makeVisible();
        }

        System.out.println(c);
    }
}