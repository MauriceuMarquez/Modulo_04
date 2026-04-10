package logistica;

public class OrdenarG10 {

    public <T extends Comparable<T>> void ordenarInsercionG10(PaqueteG10<T>[] zonaG10) {
        int limiteG10 = zonaG10.length;
        for (int cursorG10 = 1; cursorG10 < limiteG10; cursorG10++) {
            PaqueteG10<T> objetivoG10 = zonaG10[cursorG10];
            if (objetivoG10 == null) continue; [cite: 35, 110]

            int punteroAtrasG10 = cursorG10 - 1;
            
            while (punteroAtrasG10 >= 0 && zonaG10[punteroAtrasG10] != null) {
                T prioridadA = zonaG10[punteroAtrasG10].getPrioridadG10();
                T prioridadB = objetivoG10.getPrioridadG10();

                if (prioridadA.compareTo(prioridadB) < 0) { [cite: 56]
                    zonaG10[punteroAtrasG10 + 1] = zonaG10[punteroAtrasG10];
                    punteroAtrasG10--;
                } else {
                    break;
                }
            }
            zonaG10[punteroAtrasG10 + 1] = objetivoG10;
        }
    }

    public <T extends Comparable<T>> void ordenarQuickSortG10(PaqueteG10<T>[] zonaG10, int inicioG10, int finG10) {
        if (inicioG10 < finG10) {
            int indiceParticionG10 = segmentarZonaG10(zonaG10, inicioG10, finG10);
            ordenarQuickSortG10(zonaG10, inicioG10, indiceParticionG10 - 1);
            ordenarQuickSortG10(zonaG10, indiceParticionG10 + 1, finG10);
        }
    }

    private <T extends Comparable<T>> int segmentarZonaG10(PaqueteG10<T>[] arregloG10, int bajoG10, int altoG10) {
        T valorReferenciaG10 = arregloG10[altoG10].getPrioridadG10();
        int marcadorG10 = (bajoG10 - 1);

        for (int exploradorG10 = bajoG10; exploradorG10 < altoG10; exploradorG10++) {
            if (arregloG10[exploradorG10].getPrioridadG10().compareTo(valorReferenciaG10) > 0) { [cite: 56]
                marcadorG10++;
                permutarElementosG10(arregloG10, marcadorG10, exploradorG10);
            }
        }
        permutarElementosG10(arregloG10, marcadorG10 + 1, altoG10);
        return marcadorG10 + 1;
    }

    private <T extends Comparable<T>> void permutarElementosG10(PaqueteG10<T>[] matrizG10, int pos1G10, int pos2G10) {
        PaqueteG10<T> auxiliarG10 = matrizG10[pos1G10];
        matrizG10[pos1G10] = matrizG10[pos2G10];
        matrizG10[pos2G10] = auxiliarG10;
    }
}