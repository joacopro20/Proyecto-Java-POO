package ec.edu.epn.proyecto;

public class Venta {
    private final String numeroFactura;
    private final Producto producto;
    private final int cantidadVendida;
    private final double descuentoAplicado;
    private double subtotalVenta;
    private double gananciaGenerada;

    public Venta(String numeroFactura, Producto producto, int cantidadVendida) {
        this(numeroFactura, producto, cantidadVendida, 0.0);
    }

    public Venta(String numeroFactura, Producto producto, int cantidadVendida, double descuentoAplicado) {
        if (numeroFactura == null || numeroFactura.isBlank() || producto == null) {
            throw new IllegalArgumentException("Datos de factura o producto inválidos.");
        }
        this.numeroFactura = numeroFactura;
        this.producto = producto;
        this.cantidadVendida = cantidadVendida;
        this.descuentoAplicado = descuentoAplicado;
        this.subtotalVenta = 0.0;
        this.gananciaGenerada = 0.0;
    }

    public void procesar() throws StockInsuficienteException {
        producto.vender(cantidadVendida);
        this.subtotalVenta = producto.calcularSubtotal(cantidadVendida, descuentoAplicado);
        this.gananciaGenerada = this.subtotalVenta - (producto.getPrecioCompra() * cantidadVendida);
    }

    public String getNumeroFactura() { return numeroFactura; }
    public int getCantidadVendida() { return cantidadVendida; }
    public double getSubtotalVenta() { return subtotalVenta; }
    public double getGanancia() { return gananciaGenerada; }
}