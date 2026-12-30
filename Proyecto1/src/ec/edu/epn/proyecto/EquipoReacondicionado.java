package ec.edu.epn.proyecto;

public class EquipoReacondicionado extends EquipoNuevo {
    private final int diasGarantia;

    public EquipoReacondicionado(String codigo, String nombre, double precioCompra, double precioVenta, int stock, int diasGarantia) {
        super(codigo, nombre, precioCompra, precioVenta, stock);
        if (diasGarantia <= 0) {
            throw new IllegalArgumentException("Los días de garantía deben ser mayores a cero.");
        }
        this.diasGarantia = diasGarantia;
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        double base = super.calcularSubtotal(cantidad);
        if (diasGarantia <= 30) {
            return base * 0.85;
        }
        return base;
    }

    public int getDiasGarantia() {
        return diasGarantia;
    }

    @Override
    public String toString() {
        return super.toString() + " · Reacondicionado (Garantía: " + diasGarantia + " días)";
    }
}