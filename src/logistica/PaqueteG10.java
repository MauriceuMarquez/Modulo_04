package logistica;

public class PaqueteG10<T extends Comparable<T>> {

    private String idPaqueteG10;
    private double pesoG10;
    private T prioridadG10;
    private int valorG10;
    private int zonaG10;

    public PaqueteG10(String idPaqueteG10, double pesoG10, T prioridadG10,
                      int valorG10, int zonaG10) {
        this.idPaqueteG10 = idPaqueteG10;
        this.pesoG10 = pesoG10;
        this.prioridadG10 = prioridadG10;
        this.valorG10 = valorG10;
        this.zonaG10 = zonaG10;
    }

    public String getIdPaqueteG10() { return idPaqueteG10; }
    public double getPesoG10() { return pesoG10; }
    public T getPrioridadG10() { return prioridadG10; }
    public int getValorG10() { return valorG10; }
    public int getZonaG10() { return zonaG10; }

    @Override
    public String toString() {
        return idPaqueteG10 +
                " | peso=" + pesoG10 +
                " | prioridad=" + prioridadG10 +
                " | valor=" + valorG10 +
                " | zona=" + zonaG10;
    }
}