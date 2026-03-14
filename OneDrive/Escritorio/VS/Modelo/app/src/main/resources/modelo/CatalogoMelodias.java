package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CatalogoMelodias {
    private ArrayList<Melodia> melodias;

    public CatalogoMelodias() {
        melodias = new ArrayList<>();
    }

    public boolean agregarMelodia(Melodia melodia) {
        boolean bandera = true;
        for (Melodia melodia1 : melodias) {
            if (melodia1.equals(melodia)) {
                bandera = false;
            } else
                bandera = true;
        }
        if (bandera) {
            melodias.add(melodia);
        }
        return bandera;
    }

    public String mostrarMelodias() {
        String cadena = "";

        for (Melodia melodia : melodias) {
            cadena += melodia + "\n";
        }
        return cadena;
    }

    /**
     * Metodo para saber la cantidad de melodias que tiene cada genero
     * params
     * return HashMap
     */

    public HashMap cantidadGeneroMelodias() {
        HashMap<String, Integer> mapa = new HashMap<>();
        for (Melodia melodia : melodias) {
            if (!mapa.containsKey(melodia.getGeneroMusical())) {
                mapa.put(melodia.getGeneroMusical(), 1);

            } else {
                int valor = mapa.get(melodia.getGeneroMusical());
                valor++;
                mapa.put(melodia.getGeneroMusical(), valor);
            }
        }
        return mapa;
    }

    public HashSet todosLosGeneros() {
        HashSet<String> hs = new HashSet();
        for (Melodia melodia : melodias) {
            hs.add(melodia.getGeneroMusical());
        }
        return hs;
    }

    public double valorDeColeccion() {
        double valorTotal = 0;
        for (Melodia melodia : melodias) {
            valorTotal += melodia.getPrecio();
        }
        return valorTotal;
    }

    public HashSet listaCantantes() {
        HashSet<String> listaCantantes = new HashSet();
        for(Melodia melodia : melodias){
            listaCantantes.add(melodia.getCantante());
        }
        return listaCantantes;
    }

    public ArrayList<Melodia> obtenerMelodiasGenero(String genero) {
        ArrayList<Melodia> canciones = new ArrayList();
        for (Melodia melodia : melodias) {
            if (genero.equalsIgnoreCase(melodia.getGeneroMusical())) {
                canciones.add(melodia);
            }
        }
        return canciones;
    }
    public boolean eliminarMelodia(String nombre) {
        for(int i = 0; i < melodias.size(); i++) {
            if (melodias.get(i).getNombreCancion().equalsIgnoreCase(nombre)) {
                melodias.remove(i);
                return true;
            }
        }
        return false;
    }

    public Melodia buscarMelodia(String nombre) {
        for (Melodia melodia : melodias) {
            if (melodia.getNombreCancion().equalsIgnoreCase(nombre)) {
                return melodia;
            }
        }
        return null;
    }

    public boolean modificarMelodia(String nombre, Melodia nuevaMelodia) {
        for (int i = 0; i < melodias.size(); i++) {
            if (melodias.get(i).getNombreCancion().equalsIgnoreCase(nombre)) {
                melodias.set(i, nuevaMelodia);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Melodia> melodiasDeArtista(String cantante) {
        ArrayList<Melodia> lista = new ArrayList();
        for (Melodia melodia : melodias) {
            if (melodia.getCantante().equalsIgnoreCase(cantante)) {
                lista.add(melodia);
            }
        }
        return lista;
    }
}