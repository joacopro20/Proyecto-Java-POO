package ec.edu.epn.proyecto;

public class StockInsuficienteException extends Exception {
    private final int solicitado;
    private final int disponible;

    public StockInsuficienteException(String nombre, int solicitado, int disponible) {
        super("Stock insuficiente de " + nombre + ": pidió " + solicitado + ", hay " + disponible);
        this.solicitado = solicitado;
        this.disponible = disponible;
    }

    public int getSolicitado() {
        return solicitado;
    }

    public int getDisponible() {
        return disponible;
    }
}