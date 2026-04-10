package logistica;

import java.util.ArrayList;
import java.util.List;

public class SeleccionarCargaG10 {

    /**
     * TÉCNICA 1: RECURSIVIDAD
     * Evalúa si conviene incluir o no cada paquete para maximizar valorización[cite: 73, 74].
     */
    public int seleccionRecursivaG10(int capacidad, List<PaqueteG10<?>> paquetes, int n) {
        // Caso base: no hay más paquetes o el camión está lleno [cite: 73]
        if (n == 0 || capacidad == 0) return 0;

        // Si el peso excede la capacidad actual, saltar paquete [cite: 70]
        if (paquetes.get(n - 1).getPesoG10() > capacidad) {
            return seleccionRecursivaG10(capacidad, paquetes, n - 1);
        } else {
            // Decisión: Máximo entre incluir el paquete o dejarlo [cite: 73]
            return Math.max(
                paquetes.get(n - 1).getValorG10() + 
                seleccionRecursivaG10(capacidad - (int)paquetes.get(n - 1).getPesoG10(), paquetes, n - 1),
                seleccionRecursivaG10(capacidad, paquetes, n - 1)
            );
        }
    }

    /**
     * TÉCNICA 2: PROGRAMACIÓN DINÁMICA
     * Variante del problema de la mochila 0/1 para selección óptima[cite: 75, 117].
     */
    public void seleccionDPG10(int capacidad, List<PaqueteG10<?>> paquetes) {
        int nG10 = paquetes.size();
        int[][] tablaDPG10 = new int[nG10 + 1][capacidad + 1];

        // Llenado de la matriz de decisiones [cite: 75]
        for (int i = 0; i <= nG10; i++) {
            for (int w = 0; w <= capacidad; w++) {
                if (i == 0 || w == 0) {
                    tablaDPG10[i][w] = 0;
                } else if (paquetes.get(i - 1).getPesoG10() <= w) {
                    tablaDPG10[i][w] = Math.max(
                        paquetes.get(i - 1).getValorG10() + tablaDPG10[i - 1][w - (int)paquetes.get(i - 1).getPesoG10()],
                        tablaDPG10[i - 1][w]
                    );
                } else {
                    tablaDPG10[i][w] = tablaDPG10[i - 1][w];
                }
            }
        }

        // Recuperación de paquetes seleccionados para la salida [cite: 81, 117]
        System.out.println("\n🚚 PAQUETES SELECCIONADOS PARA EL CAMIÓN (DP):");
        int resultadoG10 = tablaDPG10[nG10][capacidad];
        int pesoRestanteG10 = capacidad;
        
        for (int i = nG10; i > 0 && resultadoG10 > 0; i--) {
            if (resultadoG10 != tablaDPG10[i - 1][pesoRestanteG10]) {
                PaqueteG10<?> p = paquetes.get(i - 1);
                System.out.println(" -> " + p.getIdPaqueteG10() + " [Valor: " + p.getValorG10() + ", Peso: " + p.getPesoG10() + "]");
                resultadoG10 -= p.getValorG10();
                pesoRestanteG10 -= (int)p.getPesoG10();
            }
        }
        System.out.println("VALORIZACIÓN TOTAL MÁXIMA: " + tablaDPG10[nG10][capacidad] + " [cite: 71]");
    }
}