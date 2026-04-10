package logistica;

import java.util.*;

public class PrincipalG10 {
    public static void main(String[] args) {
        // 1. LECTURA (Estudiante 1) [cite: 105]
        LeerArchivoG10 lectorG10 = new LeerArchivoG10();
        List<String[]> datosCrudosG10 = lectorG10.procesarArchivoG10("datos.txt"); [cite: 42]

        // 2. MODELADO Y MATRIZ (Estudiante 2) [cite: 109, 111]
        List<PaqueteG10<String>> listaParaSeleccionG10 = new ArrayList<>();
        GestionarMatrizG10 gestorG10 = new GestionarMatrizG10();
        PaqueteG10<String>[][] matrizZonasG10 = (PaqueteG10<String>[][]) gestorG10.crearContenedorG10(lectorG10.totalZonasG10, lectorG10.paquetesPorZonaG10); [cite: 35]

        for (String[] fila : datosCrudosG10) {
            PaqueteG10<String> p = new PaqueteG10<>(fila[0], Double.parseDouble(fila[1]), fila[2], Integer.parseInt(fila[3]), Integer.parseInt(fila[4]));
            listaParaSeleccionG10.add(p);
        }
        gestorG10.cargarMatriz((List) listaParaSeleccionG10);
        
        System.out.println("=== MATRIZ ANTES DEL ORDENAMIENTO ==="); [cite: 79]
        gestorG10.mostrarMatriz();

        // 3. ORDENAMIENTO (Estudiante 3) [cite: 112, 114]
        OrdenarG10 ordenadorG10 = new OrdenarG10();
        for (int i = 0; i < matrizZonasG10.length; i++) {
            // Aplicando QuickSort a cada zona (fila) [cite: 66, 114]
            ordenadorG10.ordenarQuickSortG10(matrizZonasG10[i], 0, matrizZonasG10[i].length - 1);
        }
        
        System.out.println("\n=== MATRIZ DESPUÉS DEL ORDENAMIENTO (QuickSort) ==="); [cite: 80]
        gestorG10.mostrarMatriz();

        // 4. SELECCIÓN DE CARGA (Tu parte - Estudiante 4) [cite: 116, 117]
        SeleccionarCargaG10 seleccionG10 = new SeleccionarCargaG10();
        System.out.println("\n--- INICIANDO PROCESO DE SELECCIÓN ---");
        
        // Ejecución de Recursividad [cite: 73]
        int maxValG10 = seleccionG10.seleccionRecursivaG10(lectorG10.capacidadCamionG10, listaParaSeleccionG10, listaParaSeleccionG10.size());
        System.out.println("Valor máximo detectado por Recursividad: " + maxValG10);

        // Ejecución de Programación Dinámica [cite: 75]
        seleccionG10.seleccionDPG10(lectorG10.capacidadCamionG10, listaParaSeleccionG10);
    }
}