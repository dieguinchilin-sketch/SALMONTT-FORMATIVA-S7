package data;

import model.Salmontt4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private String rutaArchivo;

    public DataManager(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    // Lee el archivo .txt y carga los datos en una colección (ArrayList)
    public List<Salmontt4> cargarCentrosDesdeArchivo() {
        List<Salmontt4> centros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(";");

                // Validación de cantidad de columnas
                if (partes.length != 3) {
                    System.out.println("Línea con formato incorrecto, se omite: " + linea);
                    continue;
                }

                String nombre = partes[0].trim();
                String comuna = partes[1].trim();
                int produccion;

                // Validación de número (try-catch)
                try {
                    produccion = Integer.parseInt(partes[2].trim());
                } catch (NumberFormatException e) {
                    System.out.println("Producción no numérica en línea: " + linea);
                    continue;
                }

                centros.add(new Salmontt4(nombre, comuna, produccion));
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return centros;
    }
}
