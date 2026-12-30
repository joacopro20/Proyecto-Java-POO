package ec.edu.epn.proyecto;

import java.util.Locale;

public abstract class Producto {
    public static final double IVA = 0.15;
    private static int creados = 0;

    private final String codigo;
    private final String nombre;
    private final double precioCompra;
    private double precioVenta;

    public Producto(String codigo, String nombre, double precioCompra, double precioVenta) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El código y el nombre son obligatorios.");
        }
        if (precioCompra <= 0 || precioVenta <= precioCompra) {
            throw new IllegalArgumentException("Precios inválidos para: " + nombre);
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        creados++;
    }

    // Polimorfismo estático (Sobrecarga 1)
    public double calcularSubtotal(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
        }
        return precioVenta * cantidad;
    }

    // Polimorfismo estático (Sobrecarga 2)
    public double calcularSubtotal(int cantidad, double descuento) {
        if (descuento < 0 || descuento >= 1) {
            throw new IllegalArgumentException("Descuento inválido: " + descuento);
        }
        return calcularSubtotal(cantidad) * (1 - descuento);
    }

    public abstract void vender(int cantidad) throws StockInsuficienteException;
    public abstract boolean isAgotado();

    public boolean setPrecioVenta(double nuevoPrecioVenta) {
        if (nuevoPrecioVenta <= this.precioCompra) {
            return false;
        }
        this.precioVenta = nuevoPrecioVenta;
        return true;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioCompra() { return precioCompra; }
    public double getPrecioVenta() { return precioVenta; }
    public static int getCreados() { return creados; }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%s] %s - PVP: $%.2f", codigo, nombre, precioVenta);
    }
}