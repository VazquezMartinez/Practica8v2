package practica5;

import java.awt.Color;
import java.awt.Graphics;

public class Visualizar {

    public static void carta(Carta c, Posicion p){

        Square carta = new Square();
        carta.changeSize(100);
        carta.moveHorizontal(p.getX());
        carta.moveVertical(p.getY());
        carta.makeVisible();

        Canvas canvas = Canvas.getCanvas();

        Graphics g = canvas.getGraphics();

        g.setColor(Color.BLACK);

        g.drawString(String.valueOf(c.getValor()), 
                     p.getX() + 40, 
                     p.getY() + 50);
    }
}