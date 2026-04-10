package logistica;

import java.io.*;
import java.util.*;

public class LeerArchivoG10 {

    public int capacidadCamionG10;
    public int totalZonasG10;
    public int paquetesPorZonaG10;

    public List<String[]> procesarArchivoG10(String ruta) {

        List<String[]> paquetes = new ArrayList<>();

        try (BufferedReader lectorG10 = new BufferedReader(new FileReader(ruta))) {

            capacidadCamionG10 =
                    Integer.parseInt(lectorG10.readLine().split("=")[1]);

            totalZonasG10 =
                    Integer.parseInt(lectorG10.readLine().split("=")[1]);

            paquetesPorZonaG10 =
                    Integer.parseInt(lectorG10.readLine().split("=")[1]);

            lectorG10.readLine(); // cabecera

            String linea;

            while ((linea = lectorG10.readLine()) != null) {
                paquetes.add(linea.split(","));
            }

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return paquetes;
    }
}