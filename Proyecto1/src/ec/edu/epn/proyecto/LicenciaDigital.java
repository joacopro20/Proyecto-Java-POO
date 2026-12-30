package ec.edu.epn.proyecto;

public class LicenciaDigital extends Producto {
    private final String claveActivacion;

    public LicenciaDigital(String codigo, String nombre, double precioCompra, double precioVenta, String claveActivacion) {
        super(codigo, nombre, precioCompra, precioVenta);
        if (claveActivacion == null || claveActivacion.isBlank()) {
            throw new IllegalArgumentException("La clave de activación es obligatoria.");
        }
        this.claveActivacion = claveActivacion;
    }

    @Override
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
        }
    }

    @Override
    public boolean isAgotado() {
        return false;
    }

    public String getClaveActivacion() {
        return claveActivacion;
    }

    @Override
    public String toString() {
        return super.toString() + " [Digital - Clave: " + claveActivacion + "]";
    }
}