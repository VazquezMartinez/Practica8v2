package modelo;
import java.util.Objects;

 /**
  * @author Ivan Alonso Vazquez Martinez
  * @version 1.0
  */

public class Melodia {
    private String nombreCancion;
    private String compositor;
    private String cantante;
    private int anio;
    private String generoMusical;
    private double precio;
    private String formato;

    public Melodia(String nombreCancion, String compositor, String cantante, int anio, String generoMusical, double precio, String formato) {
        this.nombreCancion = nombreCancion;
        this.compositor = compositor;
        this.cantante = cantante;
        this.anio = anio;
        this.generoMusical = generoMusical;
        this.precio = precio;
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "Melodia{" +
                "nombreCancion='" + nombreCancion + '\'' +
                ", compositor='" + compositor + '\'' +
                ", cantante='" + cantante + '\'' +
                ", anio=" + anio +
                ", generoMusical='" + generoMusical + '\'' +
                ", precio=" + precio +
                ", formato='" + formato + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) { 
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Melodia other = (Melodia) obj;
        if (this.anio != other.anio) {
            return false;
        }
        if (!Objects.equals(this.nombreCancion, other.nombreCancion)) {
            return false;
        }
        return Objects.equals(this.compositor, other.compositor);
    }

    public String getNombreCancion() {
        return nombreCancion;
    }

    public void setNombreCancion(String nombreCancion) {
        this.nombreCancion = nombreCancion;
    }

    public String getCompositor() {
        return compositor;
    }

    public void setCompositor(String compositor) {
        this.compositor = compositor;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
}
