package modelo;

import vista.Vista;

public class Main {
        public static void main(String[] args) {
        CatalogoMelodias modelo = new CatalogoMelodias();
        Vista vista = new Vista();
        System.out.println("===== Menu de Melodias =====");
        Controlador controlador = new Controlador (modelo, vista);
        controlador.iniciar();
    }
}
