package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import vista.Vista;

public class Controlador {
    private CatalogoMelodias modelo;
    private Vista vista;

    public Controlador(CatalogoMelodias modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void insertarMelodia() {
        Melodia melodia = vista.capturarMelodia();
        boolean bandera = modelo.agregarMelodia(melodia);
        vista.exitoInsertar(bandera);
    }

    public void mostrarMelodias() {
        String cadena = modelo.mostrarMelodias();
        vista.mostrarTodasLasMelodias(cadena);
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    insertarMelodia();
                    break;
                case 2:
                    mostrarMelodias();
                    break;
                case 3:
                    mostrarCantidadXGenero();
                    break;
                case 4:
                    mostrarGeneroColeccion();
                    break;
                case 5:
                    mostrarValorDeColeccion();
                    break;
                case 6:
                    mostrarListaCantantes();
                    break;
                case 7:
                    mostrarTodasDeUnGenero();
                    break;
                case 8:
                    mostrarEliminarMelodia();
                    break;
                case 9:
                    mostrarBuscarMelodia();
                    break;
                case 10:
                    mostrarModificarMelodia();
                    break;
                case 11:
                    mostrarMelodiasDeArtista();
                    break;
                case 12:
                    System.out.println("Terminando programa");
                    break;
                default:
                    System.out.println("Seleccione una opcion valida");
            }
        } while (opcion != 12);
    }

    public void mostrarCantidadXGenero() {
        HashMap hm = modelo.cantidadGeneroMelodias();
        vista.mostrarHashMap(hm);
    }

    public void mostrarGeneroColeccion() {
        HashSet hs = modelo.todosLosGeneros();
        vista.mostrarHashSet(hs);
    }

    public void mostrarValorDeColeccion() {
        double valor = modelo.valorDeColeccion();
        vista.mostrarValorTotalColeccion(valor);
    }

    public void mostrarListaCantantes() {
        HashSet hs = modelo.listaCantantes();
        vista.mostrarHashSet(hs);
    }
    
    public void mostrarTodasDeUnGenero() {
        String genero = vista.leeCadena("Genero:");
        ArrayList<Melodia> canciones = modelo.obtenerMelodiasGenero(genero);
        vista.mostrarCancionesUnGenero(canciones, genero);
    }
    
    public void mostrarEliminarMelodia() {
        String nombre = vista.leeCadena("Nombre de la melodia a eliminar:");
        boolean eliminado = modelo.eliminarMelodia(nombre);
        vista.mostrarEliminarMelodia(eliminado);
    }

    public void mostrarBuscarMelodia() {
        String nombre = vista.leeCadena("Nombre de la melodia a buscar:");
        Melodia melodia = modelo.buscarMelodia(nombre);
        vista.mostrarBuscarMelodia(melodia);
    }

    public void mostrarModificarMelodia() {
        String nombre = vista.leeCadena("Nombre de la melodia a modificar:");
        Melodia nueva = vista.capturarMelodia();
        boolean modificado = modelo.modificarMelodia(nombre, nueva);
        vista.mostrarModificarMelodia(modificado);
    }

    public void mostrarMelodiasDeArtista() {
        String cantante = vista.leeCadena("Nombre del cantante:");
        ArrayList<Melodia> lista = modelo.melodiasDeArtista(cantante);
        vista.mostrarCancionesUnGenero(lista, cantante);
    }
}
