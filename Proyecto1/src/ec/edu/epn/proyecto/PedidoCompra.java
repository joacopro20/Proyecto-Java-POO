package ec.edu.epn.proyecto;

public class PedidoCompra {
    private final String numeroOrden;
    private final EquipoNuevo equipo;
    private final int cantidadComprada;
    private double inversionTotal;
    private boolean procesado;

    public PedidoCompra(String numeroOrden, EquipoNuevo equipo, int cantidadComprada) {
        if (numeroOrden == null || numeroOrden.isBlank()) {
            throw new IllegalArgumentException("El número de orden es obligatorio.");
        }
        if (equipo == null) {
            throw new IllegalArgumentException("Debe asociar un equipo electrónico válido.");
        }
        if (cantidadComprada <= 0) {
            throw new IllegalArgumentException("La cantidad comprada debe ser mayor a cero.");
        }
        this.numeroOrden = numeroOrden;
        this.equipo = equipo;
        this.cantidadComprada = cantidadComprada;
        this.inversionTotal = 0.0;
        this.procesado = false;
    }

    public void procesar() {
        if (procesado) {
            throw new IllegalStateException("La orden " + numeroOrden + " ya fue procesada.");
        }
        equipo.reponerStock(cantidadComprada);
        this.inversionTotal = equipo.getPrecioCompra() * cantidadComprada;
        this.procesado = true;
    }

    public String getNumeroOrden() { return numeroOrden; }
    public int getCantidadComprada() { return cantidadComprada; }
    public double getInversionTotal() { return inversionTotal; }
    public boolean isProcesado() { return procesado; }
}