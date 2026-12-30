package ec.edu.epn.proyecto;

import java.util.ArrayList;
import java.util.Locale;

public class EstadoFinanciero {
    private final ArrayList<Producto> catalogo;
    private double gananciaTotalNeta;
    private double ingresosBrutos;
    private double inversionCompras;

    public EstadoFinanciero() {
        this.catalogo = new ArrayList<Producto>();
        this.gananciaTotalNeta = 0.0;
        this.ingresosBrutos = 0.0;
        this.inversionCompras = 0.0;

        this.catalogo.add(new EquipoNuevo("L01", "Laptop Lenovo IdeaPad", 520.00, 750.00, 8));
        this.catalogo.add(new EquipoNuevo("C01", "Celular Samsung Galaxy A55", 240.00, 380.00, 15));
        this.catalogo.add(new EquipoNuevo("T01", "Tablet iPad 10ma Gen", 310.00, 460.00, 10));
        this.catalogo.add(new EquipoReacondicionado("R01", "iPhone 13 Reacondicionado", 300.00, 500.00, 4, 15));
    }

    public void agregarProducto(Producto p) {
        if (p == null) {
            throw new IllegalArgumentException("No se puede agregar un dispositivo nulo.");
        }
        this.catalogo.add(p);
    }

    public Producto getProducto(int indice) {
        return this.catalogo.get(indice);
    }

    public void listarCatalogo() {
        System.out.println("\n--- CATÁLOGO DE DISPOSITIVOS ELECTRÓNICOS ---");
        for (int i = 0; i < catalogo.size(); i++) {
            System.out.println(i + ". " + catalogo.get(i).toString());
        }
    }

    // Sobrecarga 1: sin descuento promocional
    public void registrarVentaExterna(int indiceCatalogo, int cantidad, String numFactura)
            throws StockInsuficienteException {
        registrarVentaExterna(indiceCatalogo, cantidad, 0.0, numFactura);
    }

    // Sobrecarga 2: con descuento promocional
    public void registrarVentaExterna(int indiceCatalogo, int cantidad, double descuento, String numFactura)
            throws StockInsuficienteException {
        Producto seleccionado = catalogo.get(indiceCatalogo);
        Venta transaccion = new Venta(numFactura, seleccionado, cantidad, descuento);
        transaccion.procesar();

        this.ingresosBrutos += transaccion.getSubtotalVenta();
        this.gananciaTotalNeta += transaccion.getGanancia();
    }

    public void registrarCompra(int indiceCatalogo, int cantidad, String numOrden) {
        Producto seleccionado = catalogo.get(indiceCatalogo);
        if (!(seleccionado instanceof EquipoNuevo)) {
            throw new IllegalArgumentException("El dispositivo seleccionado no admite reposición de stock.");
        }
        PedidoCompra orden = new PedidoCompra(numOrden, (EquipoNuevo) seleccionado, cantidad);
        orden.procesar();
        this.inversionCompras += orden.getInversionTotal();
    }

    public void mostrarReporteCierre() {
        double ivaReferencial = ingresosBrutos * Producto.IVA;

        System.out.printf(Locale.US, "%n==============================================%n");
        System.out.printf(Locale.US, "        REPORTE DE CIERRE FINANCIERO          %n");
        System.out.printf(Locale.US, "==============================================%n");
        System.out.printf(Locale.US, "Equipos registrados (static): %d%n", Producto.getCreados());
        System.out.printf(Locale.US, "Ingresos Brutos:            $%10.2f%n", ingresosBrutos);
        System.out.printf(Locale.US, "IVA Referencial (%.0f%%):      $%10.2f%n", (Producto.IVA * 100), ivaReferencial);
        System.out.printf(Locale.US, "Inversión en Compras:       $%10.2f%n", inversionCompras);
        System.out.printf(Locale.US, "Ganancia Neta Limpia:       $%10.2f%n", gananciaTotalNeta);
        System.out.printf(Locale.US, "==============================================%n");
        listarCatalogo();
    }
}