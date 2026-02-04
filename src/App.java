import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Articulo> inventario = new ArrayList<>();

        int opcion;

        do {
            System.out.println("GESTISIMAL");
            System.out.println("1. Listado");
            System.out.println("2. Alta");
            System.out.println("3. Baja");
            System.out.println("4. Modificación");
            System.out.println("5. Entrada de stock");
            System.out.println("6. Venta");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = Integer.parseInt(System.console().readLine());

            switch (opcion) {
                case 1:
                    System.out.println("LISTADO");
                    for (Articulo a : inventario) {
                        System.out.println(a);
                    }
                    break;

                case 2:
                    System.out.println("ALTA");
                    System.out.print("Código: ");
                    String codigo = System.console().readLine();

                    if (buscar(inventario, codigo) != -1) {
                        System.out.println("El código ya existe.");
                        break;
                    }

                    System.out.print("Descripción: ");
                    String descripcion = System.console().readLine();

                    System.out.print("Precio Compra: ");
                    double PrecioCompra = Double.parseDouble(System.console().readLine());

                    System.out.print("Precio Venta: ");
                    double PrecioVenta = Double.parseDouble(System.console().readLine());

                    System.out.print("Stock inicial: ");
                    int stock = Integer.parseInt(System.console().readLine());

                    inventario.add(new Articulo(codigo, descripcion, PrecioCompra, PrecioVenta, stock));
                    System.out.println("Articulo añadido.");
                    break;

                case 3:
                    System.out.println("BAJA");
                    System.out.print("Código: ");
                    codigo = System.console().readLine();

                    int pos = buscar(inventario, codigo);
                    if (pos == -1) {
                        System.out.println("El código no existe.");
                    } else {
                        inventario.remove(pos);
                        System.out.println("Artículo eliminado.");
                    }
                    break;

                case 4:
                    System.out.println("MODIFICACIÓN");
                    System.out.print("Código: ");
                    codigo = System.console().readLine();

                    pos = buscar(inventario, codigo);

                    if (pos == -1) {
                        System.out.println("El código no existe.");
                        break;
                    }

                    Articulo art = inventario.get(pos);

                    System.out.print("Nueva descripción(" + art.getdescripcion() + "): ");
                    String NuevaDesc = System.console().readLine();
                    if (!NuevaDesc.isEmpty()) {
                        art.setDescripcion(NuevaDesc);
                    }

                    System.out.print("Nuevo precio de compra (" + art.getPrecioCompra() + "): ");
                    String PrecioCompraNew = System.console().readLine();
                    if (!PrecioCompraNew.isEmpty()) {
                        art.setPrecioCompra(Double.parseDouble(PrecioCompraNew));
                    }

                    System.out.print("Nuevo precio de compra (" + art.getPrecioCompra() + "): ");
                    String PrecioVentaNew = System.console().readLine();
                    if (!PrecioVentaNew.isEmpty()) {
                        art.setPrecioCompra(Double.parseDouble(PrecioVentaNew));
                    }

                    System.out.print("Nuevo stock (" + art.getstock() + "): ");
                    String NewStock = System.console().readLine();
                    if (!NewStock.isEmpty()) {
                        art.setPrecioCompra(Integer.parseInt(NewStock));
                    }

                    System.out.println("Artículo modificado.");
                    break;

                case 5:
                    System.out.println("ENTRADA DE STOCK");
                    System.out.print("Código: ");
                    codigo = System.console().readLine();

                    pos = buscar(inventario, codigo);
                    if (pos == -1) {
                        System.out.println("El código no existe.");
                        break;
                    }

                    System.out.print("Cantidad a añadir: ");
                    int cantidad = Integer.parseInt(System.console().readLine());

                    Articulo a = inventario.get(pos);
                    a.setstock(a.getstock() + cantidad);
                    System.out.println("Stock actualizado.");
                    break;

                case 6:
                    System.out.println("-- VENTA --");

                    double total = 0;
                    String factura = "\n-- FACTURA --\n";

                    while (true) {
                        System.out.print("Código (0 para terminar): ");
                        codigo = System.console().readLine();

                        if (codigo.equals("0")) {
                            break;
                        }

                        pos = buscar(inventario, codigo);
                        if (pos == -1) {
                            System.out.println("Código no encontrado.");
                            continue;
                        }
                        a = inventario.get(pos);

                        System.out.print("Cantidad: ");
                        cantidad = Integer.parseInt(System.console().readLine());

                        if (cantidad > a.getstock()) {
                            System.out.println("No hay stock suficente.");
                            continue;
                        }

                        a.setstock(a.getstock() - cantidad);

                        double subtotal = cantidad * a.getPrecioVenta();
                        total += subtotal;

                        factura += cantidad + " x " + a.getdescripcion() + " = " + subtotal + "€\n";
                    }

                    if (total == 0) {
                        System.out.println("No se ha realizado ninguna venta.");
                        break;
                    }

                    double iva = total * 0.21;
                    double totalfinal = total + iva;

                    factura += "Subtotal: " + total + "€\n";
                    factura += "IVA(21%): " + iva + "€\n";
                    factura += "TOTAL: " + totalfinal + "€\n";

                    System.out.println(factura);
                    break;

                case 7:
                    System.out.println("Saliendo del programa");
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 7);
    }

    public static int buscar(ArrayList<Articulo> lista, String codigo) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getcodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }
}
