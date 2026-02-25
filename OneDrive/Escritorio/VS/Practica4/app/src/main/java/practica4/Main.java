package practica4;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();
        int opcion;

        do {
            System.out.println("\n=== PLATAFORMA DE STREAMING ===");
            System.out.println("1. Agregar pelicula");
            System.out.println("2. Mostrar todas las peliculas");
            System.out.println("3. Buscar pelicula por titulo");
            System.out.println("4. Salir");
            System.out.print("Elige una opcióo: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Director: ");
                    String director = scanner.nextLine();

                    System.out.print("Anio de estreno: ");
                    int anio = scanner.nextInt();

                    System.out.print("Genero: ");
                    scanner.nextLine();
                    String genero = scanner.nextLine();

                    System.out.print("Duracion: ");
                    int duracion = scanner.nextInt();
                    scanner.nextLine();

                    Pelicula pelicula = new Pelicula(
                            titulo, director, anio, genero, duracion);

                    catalogo.agregarPelicula(pelicula);
                    System.out.println("Pelicula agregada correctamente.");
                    break;

                case 2:
                    System.out.println("\n=== CATALOGO ===");
                    System.out.println(catalogo.getPeliculas());
                    break;

                case 3:
                    System.out.print("Ingrese el título a buscar: ");
                    String buscar = scanner.nextLine();
                    System.out.println(catalogo.buscarPeliculaPorTitulo(buscar));
                    break;

                case 4:
                    System.out.println("Terminando");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}
