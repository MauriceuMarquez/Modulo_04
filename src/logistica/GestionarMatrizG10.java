package logistica;

import java.util.List;

public class GestionarMatrizG10 {

    private PaqueteG10<?>[][] matrizRepartoG10;

    public PaqueteG10<?>[][] crearContenedorG10(int filas, int columnas) {
        matrizRepartoG10 = new PaqueteG10[filas][columnas];
        return matrizRepartoG10;
    }

    public void cargarMatriz(List<PaqueteG10<?>> listaPaquetes) {

        int[] contador = new int[matrizRepartoG10.length];

        for (PaqueteG10<?> nuevoPaqueteG10 : listaPaquetes) {

            int zona = nuevoPaqueteG10.getZonaG10() - 1;

            if (zona >= 0 && zona < matrizRepartoG10.length
                    && contador[zona] < matrizRepartoG10[zona].length) {

                matrizRepartoG10[zona][contador[zona]] = nuevoPaqueteG10;
                contador[zona]++;
            }
        }
    }

    public void mostrarMatriz() {

        System.out.println("\n📦 MATRIZ DE PAQUETES POR ZONAS:");

        for (int i = 0; i < matrizRepartoG10.length; i++) {

            System.out.println("Zona " + (i + 1) + ":");

            for (int j = 0; j < matrizRepartoG10[i].length; j++) {

                if (matrizRepartoG10[i][j] != null) {
                    System.out.println("  " + matrizRepartoG10[i][j]);
                }
            }
        }
    }
}