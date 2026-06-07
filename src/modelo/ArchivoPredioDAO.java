package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ArchivoPredioDAO {

    public ArrayList<Predio> cargarCSV(String rutaArchivo) {

        ArrayList<Predio> listaPredios = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(",");

                if (datos.length < 4) {
                    continue;
                }

                String npn = datos[0].trim();
                String municipio = datos[1].trim();
                String direccion = datos[2].trim();
                String ficha = datos[3].trim();

                Predio predio = new Predio(
                        npn,
                        municipio,
                        direccion,
                        ficha
                );

                listaPredios.add(predio);
            }

            System.out.println("Registros cargados: " + listaPredios.size());

        } catch (IOException e) {

            System.out.println("Error al leer el archivo CSV:");
            System.out.println(e.getMessage());

        }

        return listaPredios;
    }
}