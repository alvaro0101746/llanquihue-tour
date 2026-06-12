package ui;

/**
 * Importacion de Clases
 */

import data.GestorDatos;
import model.Tour;
import java.util.ArrayList;

/**
 * Clase principal donde se ejecutara el programa
 */

public class Main {
    public static void main(String[] args) {

        GestorDatos dato = new GestorDatos();
        ArrayList<Tour> registros = dato.datosTour("src/resources/tours.txt");

        /**
         * Impresion en consola de tours disponibles y tours con sistema de filtrado
         */

        System.out.println("TOURS DISPONIBLES DE LA APP");
        System.out.println();
        for (Tour tour : registros) {
            System.out.println(tour.toString());
    }

        System.out.println();

        System.out.println("FILTRO DE TOURS: TOURS GASTRONOMICOS");
        System.out.println();
        for (Tour tour: registros) {
            if (tour.getTipo().equalsIgnoreCase("Gastronomico")) {
                System.out.println("Resultados: " + tour.getNombre());
            }
        }
    }
}