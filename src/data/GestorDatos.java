package data;

/** Importacion de clases
 *
 */

import model.Tour;
import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;

/**
 * Gestor de datos donde se almacenaran los datos en una lista y en el archivo .txt
 */

public class GestorDatos {
    public ArrayList<Tour> datosTour(String ubicacionArchivo) {
        ArrayList<Tour> lista = new ArrayList<>();
        try {
            File archivo = new File(ubicacionArchivo);
            Scanner sc = new Scanner(archivo);

            while (sc.hasNextLine()) {
                String dato = sc.nextLine();
                String[] indiceDatos = dato.split(";");

                if (indiceDatos.length == 3) {
                    String nombre = indiceDatos[0];
                    String tipo = indiceDatos[1];
                    int precio = Integer.parseInt(indiceDatos[2]);
                    lista.add(new Tour(nombre, tipo, precio));
                }
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error al leer el archivo" + e.getMessage());

        }

/**
 * Retorna la lista creada
 */
        return lista;
    }

}