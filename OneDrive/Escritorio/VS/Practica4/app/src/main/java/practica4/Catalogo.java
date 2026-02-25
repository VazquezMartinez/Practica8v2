package practica4;
import java.util.ArrayList;

public class Catalogo{

    private ArrayList<Pelicula> peliculas;

    public Catalogo(){
        peliculas = new ArrayList<>();
    }
    public void agregarPelicula(Pelicula pelicula){
        peliculas.add(pelicula);
    }
    public String getPeliculas(){
        if (peliculas.isEmpty()){
            return "El catálogo está vacío.";
        }
        String resultado = "";
        for (Pelicula p : peliculas){
            resultado += p.toString() + "\n---------------------\n";
        }
        return resultado;
    }
    public String buscarPeliculaPorTitulo(String titulo){
        for (Pelicula p : peliculas){
            if (p.getTitulo().equalsIgnoreCase(titulo)){
                return p.getInformacion();
            }
        }
        return "Pelicula no encontrada";
    }
    public String toString() {
        return getPeliculas();
    }
}
