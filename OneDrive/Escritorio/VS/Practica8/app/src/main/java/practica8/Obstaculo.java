package practica8;

public class Obstaculo implements Destruible {
    private String nombre;
    private int daño;
    private int posicionX;
    private int posicionY;

    public Obstaculo(String nombre, int daño, int x, int y) {
        this.nombre = nombre;
        this.daño = daño;
        this.posicionX = x;
        this.posicionY = y;
    }

    public String getNombre() {
        return nombre;
    }
    public int getDaño() {
        return daño;
    }
    public int getPosicionX() {
        return posicionX;
    }
    public int getPosicionY() {
        return posicionY;
    }

    @Override
    public void destruye() {
        System.out.println("Obstaculo destruido: " + nombre);
    }
}