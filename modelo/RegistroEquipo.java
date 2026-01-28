package modelo;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class RegistroEquipo {
    private String nombreArchivo;

    public RegistroEquipo() {
        this.nombreArchivo = "inventario.txt";
    }

    private boolean equipoValido(String equipo) {
        if(equipo == null || equipo.trim().isEmpty()) {
            String[] info = equipo.split("#");

            /* 
                info[0] -> desc
                info[1] -> ct
                info[2] -> mu   
            */
            /* Opcion1: convertir al tipo de dato, y verificar cada uno ---> MANEJO DE EXCEPCIONES */
            /* Opcion2: verificar con  */

            return false;
        }
        return true;
    }

    public void registrarEquipo(String equipo) {
        if(!equipoValido(equipo)){
            return;
        }

        try {
            /* Opcion 1: sobreescribir el archivo */
            //FileWriter escritor = new FileWriter(nombreArchivo);
            /* Opcion 2: agregar al final del archivo */
            FileWriter escritor = new FileWriter(nombreArchivo, true);

            escritor.write(equipo + "\n");
            escritor.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public String[] obtenerEquipos() {
        try(Scanner scanner = new Scanner(new java.io.File(nombreArchivo))) {
            StringBuilder contenido = new StringBuilder();
            while(scanner.hasNextLine()) {
                contenido.append(scanner.nextLine()).append("\n");
            }
            return contenido.toString().split("\n");
        } catch (IOException e) {
            e.printStackTrace();
        return null;
        }
    }
}
