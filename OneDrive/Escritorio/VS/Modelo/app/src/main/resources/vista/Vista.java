package vista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

import modelo.Melodia;

public class Vista {
    public Melodia capturarMelodia() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la cancion:");
        String nombreCancion = sc.nextLine();
        System.out.println("Ingrese el compositor:");
        String compositor = sc.nextLine();
        System.out.println("Ingrese el cantante:");
        String cantante = sc.nextLine();
        System.out.println("Ingrese el año:");
        int anio = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el genero musical:");
        String generoMusical = sc.nextLine();
        System.out.println("Ingrese el precio:");
        double precio = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese el formato:");
        String formato = sc.nextLine();

        Melodia melodia = new Melodia(nombreCancion, compositor, cantante, anio, generoMusical, precio, formato);
        return melodia;
    }

    public void exitoInsertar(boolean bandera) {
        String cadena = bandera ? "Melodia agregada correctamente." : "La melodia ya existe en el catalogo.";
        System.out.println(cadena);
    }

    public void mostrarTodasLasMelodias(String cadenaMelodias) {
        System.out.println("Todas los generos:");
        System.out.println(cadenaMelodias);
    }

    public int mostrarMenu() {
        System.out.println("1. Insertar melodia");
        System.out.println("2. Mostrar todas las melodias");
        System.out.println("3. Mostrar la cantidad de canciones por Genero");
        System.out.println("4. Mostrar los generos musicales");
        System.out.println("5. Mostrar el valor total de la coleccion");
        System.out.println("6. Mostrar lista de cantantes");
        System.out.println("7. Mostrar todas las canciones de un genero");
        System.out.println("8. Eliminar melodia");
        System.out.println("9. Buscar melodia");
        System.out.println("10. Modificar melodia");
        System.out.println("11. Mostrar melodias de un artista");
        System.out.println("12. Salir");
        System.out.print("Seleccione una opcion: ");
        Scanner sc = new Scanner(System.in);
        int opcion = sc.nextInt();
        return opcion;
    }

    public void mostrarHashMap(HashMap hm) {
        // modificar para que se vea bonito
        System.out.println(hm);
    }

    public String leeCadena(String cadena) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el " + cadena);
        String cadena2 = sc.nextLine();
        return cadena2;
    }

    public void mostrarHashSet(HashSet hs) {
        // modificar para que se vea bonito
        System.out.println(hs);
    }

    public void mostrarValorTotalColeccion(double valor) {
        System.out.println("El valor total de la coleccion es: " + valor);
    }
    
    public void mostrarListaCantantes(HashSet hs) {
        System.out.println("Lista de cantantes: ");
        for (Object cantante : hs) {
            System.out.println(cantante);
        }
    }

    public void mostrarCancionesUnGenero(ArrayList<Melodia> canciones, String genero) {
        System.out.println("Todas las canciones del genero: ");
        for (int i = 0; i < canciones.size(); i++) {
            System.out.println(canciones.get(i));
        }
    }

    public void mostrarEliminarMelodia(boolean eliminado) {
        if (eliminado) {
            System.out.println("Melodia eliminada ");
        } else {
            System.out.println("La melodia no existe");
        }
    }

    public void mostrarBuscarMelodia(Melodia melodia) {
        if (melodia != null) {
            System.out.println("Melodia encontrada: " + melodia);
        } else {
            System.out.println("La melodia no existe");
        }
    }

    public void mostrarModificarMelodia(boolean modificado) {
        if (modificado) {
            System.out.println("Melodia modificada");
        } else {
            System.out.println("La melodia no existe");
        }
    }

    public void mostrarMelodiasDeArtista(ArrayList<Melodia> lista, String cantante) {
        System.out.println("Todas las canciones del artista" + cantante);
        for (Melodia melodia : lista) {
            System.out.println(melodia);
        }
    }
}