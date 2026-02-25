package practica4;
public class Pelicula{

    private String titulo;
    private String director;
    private int anioEstreno;
    private String genero;
    private int duracion;
    
    public Pelicula(String titulo, String director, int anioEstreno, String genero, int duracion){
        this.titulo = titulo;
        this.director = director;
        this.anioEstreno = anioEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }
    public String getInformacion(){
        return "Titulo: " + titulo +
               "\nDirector: " + director +
               "\nAnio de estreno: " + anioEstreno +
               "\nGenero: " + genero +
               "\nDuracion: " + duracion + " minutos";
    }
    public boolean esClasica(){
        int anioActual = java.time.Year.now().getValue();
        return (anioActual - anioEstreno) > 25;
    }
    public String getTitulo(){
        return titulo;
    }
    public String toString(){
        return getInformacion();
    }
}