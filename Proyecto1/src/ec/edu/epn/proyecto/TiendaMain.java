package ec.edu.epn.proyecto;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class TiendaMain {

    public static void main(String[] args) {
        EstadoFinanciero gestor = new EstadoFinanciero();

        System.out.println("=====================================================");
        System.out.println("   SISTEMA DE GESTIÓN DE INVENTARIO ELECTRÓNICO      ");
        System.out.println("   Integrantes: Joaquin Mantilla, Kenneth Maldonado  ");
        System.out.println("=====================================================");

        try (Scanner sc = new Scanner(System.in)) {
            sc.useLocale(Locale.US);
            int opcion = -1;

            do {
                System.out.println("\n--- MENÚ PRINCIPAL ---");
                System.out.println("1. Ver catálogo de dispositivos electrónicos");
                System.out.println("2. Registrar venta externa");
                System.out.println("3. Registrar pedido de compra (reabastecer stock)");
                System.out.println("4. Agregar nuevo dispositivo al catálogo");
                System.out.println("5. Mostrar reporte de cierre financiero");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                try {
                    opcion = sc.nextInt();
                    sc.nextLine(); // Limpiar salto de línea del búfer

                    switch (opcion) {
                        case 1 -> gestor.listarCatalogo();

                        case 2 -> {
                            System.out.println("\n--- REGISTRO DE VENTA EXTERNA ---");
                            gestor.listarCatalogo();

                            System.out.print("Ingrese el índice del dispositivo: ");
                            int indice = sc.nextInt();

                            System.out.print("Ingrese la cantidad a vender: ");
                            int cantidad = sc.nextInt();

                            System.out.print("Ingrese descuento promocional (0.0 si no aplica, ej. 0.10 para 10%): ");
                            double descuento = sc.nextDouble();
                            sc.nextLine(); // Limpiar búfer

                            System.out.print("Ingrese el número de factura (ej. FAC-001): ");
                            String numFactura = sc.nextLine();

                            try {
                                gestor.registrarVentaExterna(indice, cantidad, descuento, numFactura);
                                System.out.println("-> Venta " + numFactura + " aprobada y registrada.");
                            } catch (StockInsuficienteException e) {
                                System.out.println("-> VENTA RECHAZADA: " + e.getMessage());
                                System.out.println("   Unidades disponibles en bodega: " + e.getDisponible());
                            } catch (IndexOutOfBoundsException | IllegalArgumentException e) {
                                System.out.println("-> Error en los datos de la venta: " + e.getMessage());
                            }
                        }

                        case 3 -> {
                            System.out.println("\n--- REGISTRO DE PEDIDO DE COMPRA ---");
                            gestor.listarCatalogo();

                            System.out.print("Ingrese el índice del dispositivo a reabastecer: ");
                            int indice = sc.nextInt();

                            System.out.print("Ingrese la cantidad comprada al proveedor: ");
                            int cantidad = sc.nextInt();
                            sc.nextLine(); // Limpiar búfer

                            System.out.print("Ingrese el número de orden de compra (ej. ORD-001): ");
                            String numOrden = sc.nextLine();

                            try {
                                gestor.registrarCompra(indice, cantidad, numOrden);
                                System.out.println("-> Orden " + numOrden + " aprobada. Stock actualizado.");
                            } catch (IndexOutOfBoundsException | IllegalArgumentException | IllegalStateException e) {
                                System.out.println("-> Error al procesar la compra: " + e.getMessage());
                            }
                        }

                        case 4 -> {
                            System.out.println("\n--- AGREGAR DISPOSITIVO AL CATÁLOGO ---");
                            System.out.print("Tipo de equipo (1 = Nuevo | 2 = Reacondicionado): ");
                            int tipo = sc.nextInt();
                            sc.nextLine(); // Limpiar búfer

                            System.out.print("Código del equipo (ej. L02, C02, T02): ");
                            String codigo = sc.nextLine();

                            System.out.print("Nombre del dispositivo: ");
                            String nombre = sc.nextLine();

                            System.out.print("Precio de compra (costo): ");
                            double precioCompra = sc.nextDouble();

                            System.out.print("Precio de venta al público (PVP): ");
                            double precioVenta = sc.nextDouble();

                            System.out.print("Stock inicial: ");
                            int stock = sc.nextInt();
                            sc.nextLine(); // Limpiar búfer

                            try {
                                if (tipo == 1) {
                                    gestor.agregarProducto(
                                        new EquipoNuevo(codigo, nombre, precioCompra, precioVenta, stock)
                                    );
                                    System.out.println("-> Equipo nuevo agregado correctamente.");
                                } else if (tipo == 2) {
                                    System.out.print("Días de garantía restante: ");
                                    int diasGarantia = sc.nextInt();
                                    sc.nextLine(); // Limpiar búfer

                                    gestor.agregarProducto(
                                        new EquipoReacondicionado(codigo, nombre, precioCompra, precioVenta, stock, diasGarantia)
                                    );
                                    System.out.println("-> Equipo reacondicionado agregado correctamente.");
                                } else {
                                    System.out.println("-> Tipo de equipo no válido (use 1 o 2).");
                                }
                            } catch (IllegalArgumentException e) {
                                System.out.println("-> No se pudo crear el dispositivo: " + e.getMessage());
                            }
                        }

                        case 5 -> gestor.mostrarReporteCierre();

                        case 0 -> System.out.println("Cerrando el sistema de inventario. ¡Hasta pronto!");

                        default -> System.out.println("Opción inválida. Seleccione un número del 0 al 5.");
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Error de entrada: debe ingresar un valor numérico válido.");
                    sc.nextLine(); // Descarta la línea errónea para evitar un bucle infinito
                }

            } while (opcion != 0);
        }
    }
}