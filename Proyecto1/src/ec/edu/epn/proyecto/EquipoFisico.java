package ec.edu.epn.proyecto;

public class EquipoFisico extends Producto {
    private int stock;

    public EquipoFisico(String codigo, String nombre, double precioCompra, double precioVenta, int stock) {
        super(codigo, nombre, precioCompra, precioVenta);
        if (stock < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.stock = stock;
    }

    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad a reponer inválida: " + cantidad);
        }
        this.stock += cantidad;
    }

    @Override
    public void vender(int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
        }
        if (cantidad > stock) {
            throw new StockInsuficienteException(getNombre(), cantidad, stock);
        }
        this.stock -= cantidad;
    }

    @Override
    public boolean isAgotado() {
        return stock == 0;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return super.toString() + " (Stock: " + stock + ")";
    }
}