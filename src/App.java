import java.util.ArrayList;
import java.util.Scanner;

public class App {

    // ── Productos (ArrayLists paralelos, igual que la máquina) ──
    static ArrayList<String>  nombres  = new ArrayList<>();
    static ArrayList<Double>  precios  = new ArrayList<>();
    static ArrayList<Integer> stock    = new ArrayList<>();
    static ArrayList<String>  categorias = new ArrayList<>();

    // ── Pedido actual ──
    static ArrayList<String> pedidoNombres = new ArrayList<>();
    static ArrayList<Double> pedidoPrecios = new ArrayList<>();

    // ── Variables de negocio ──
    static double ventasTotales     = 0;
    static int    clientesAtendidos = 0;
    static final String CLAVE_ADMIN = "123";

    static Scanner sc = new Scanner(System.in);

    // ══════════════════════════════════════════════════════════
    public static void main(String[] args) {

        // Carga inicial de productos
        nombres.add("Palitos de queso");  precios.add(2500.0);  stock.add(10); categorias.add("Entrada");
        nombres.add("Patacones");         precios.add(10000.0); stock.add(10); categorias.add("Entrada");
        nombres.add("Empanadas");         precios.add(2000.0);  stock.add(10); categorias.add("Entrada");

        nombres.add("Sancocho");          precios.add(25000.0); stock.add(10); categorias.add("Plato Fuerte");
        nombres.add("Frijoles");          precios.add(18000.0); stock.add(10); categorias.add("Plato Fuerte");
        nombres.add("Changua");           precios.add(12000.0); stock.add(10); categorias.add("Plato Fuerte");

        nombres.add("Limonada de cereza");precios.add(8000.0);  stock.add(10); categorias.add("Bebida");
        nombres.add("Limonada de coco");  precios.add(9000.0);  stock.add(10); categorias.add("Bebida");
        nombres.add("Jugos Naturales");   precios.add(7000.0);  stock.add(10); categorias.add("Bebida");

        nombres.add("Tiramisu");          precios.add(8000.0);  stock.add(10); categorias.add("Postre");
        nombres.add("Torta de Chocolate");precios.add(10000.0); stock.add(10); categorias.add("Postre");
        nombres.add("Brownie con Helado");precios.add(12000.0); stock.add(10); categorias.add("Postre");

        // Menú principal
        boolean salir = false;
        while (!salir) {
            System.out.println("\n========================================");
            System.out.println("     RESTAURANTE DON JUANCO");
            System.out.println("========================================");
            System.out.println("1. Soy cliente");
            System.out.println("2. Soy administrador");
            System.out.println("0. Cerrar restaurante");
            System.out.print("Seleccione una opcion: ");
            String op = sc.nextLine();
            switch (op) {
                case "1" -> menuCliente();
                case "2" -> menuAdmin();
                case "0" -> salir = true;
                default  -> System.out.println("Opcion no valida.");
            }
        }
        System.out.println("Hasta luego!");
    }

    // ══════════════════════════════════════════════════════════
    //  CLIENTE
    // ══════════════════════════════════════════════════════════
    static void menuCliente() {
        pedidoNombres.clear();
        pedidoPrecios.clear();

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Entradas");
            System.out.println("2. Platos Fuertes");
            System.out.println("3. Bebidas");
            System.out.println("4. Postres");
            System.out.println("5. Ver mi pedido");
            System.out.println("6. Facturar");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            String op = sc.nextLine();
            switch (op) {
                case "1" -> agregarProducto("Entrada");
                case "2" -> agregarProducto("Plato Fuerte");
                case "3" -> agregarProducto("Bebida");
                case "4" -> agregarProducto("Postre");
                case "5" -> verPedido();
                case "6" -> { facturar(); salir = true; }
                case "0" -> salir = true;
                default  -> System.out.println("Opcion no valida.");
            }
        }
    }

    static void agregarProducto(String categoria) {
        System.out.println("\n--- " + categoria.toUpperCase() + "S ---");
        System.out.printf("%-3s | %-22s | %-10s | %s\n", "ID", "Nombre", "Precio", "Stock");
        System.out.println("--------------------------------------------------");

        // Muestra solo los productos de esa categoría con un ID temporal
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < nombres.size(); i++) {
            if (categorias.get(i).equals(categoria)) {
                indices.add(i);
                System.out.printf("%-3d | %-22s | $%-9.0f | %d\n",
                    indices.size(), nombres.get(i), precios.get(i), stock.get(i));
            }
        }

        System.out.print("Seleccione ID (0 para volver): ");
        try {
            int id = Integer.parseInt(sc.nextLine()) - 1;
            if (id == -1) return;

            if (id < 0 || id >= indices.size()) {
                System.out.println("ID invalido.");
                return;
            }

            int i = indices.get(id); // índice real en los ArrayLists
            if (stock.get(i) <= 0) {
                System.out.println("Producto agotado.");
            } else {
                pedidoNombres.add(nombres.get(i));
                pedidoPrecios.add(precios.get(i));
                stock.set(i, stock.get(i) - 1);
                System.out.println("'" + nombres.get(i) + "' agregado al pedido.");
            }
        } catch (Exception e) {
            System.out.println("Entrada invalida.");
        }
    }

    static void verPedido() {
        System.out.println("\n--- TU PEDIDO ---");
        if (pedidoNombres.isEmpty()) {
            System.out.println("Aun no has agregado nada.");
            return;
        }
        double subtotal = 0;
        for (int i = 0; i < pedidoNombres.size(); i++) {
            System.out.printf("%d. %-22s $ %,.0f\n", (i + 1), pedidoNombres.get(i), pedidoPrecios.get(i));
            subtotal += pedidoPrecios.get(i);
        }
        System.out.printf("Subtotal: $ %,.0f\n", subtotal);
    }

    static void facturar() {
        if (pedidoNombres.isEmpty()) {
            System.out.println("No hay productos en el pedido.");
            return;
        }
        double subtotal = 0;
        for (double p : pedidoPrecios) subtotal += p;
        double iva   = subtotal * 0.19;
        double total = subtotal + iva;

        System.out.println("\n========================================");
        System.out.println("   FACTURA - RESTAURANTE DON JUANCO");
        System.out.println("========================================");
        for (int i = 0; i < pedidoNombres.size(); i++) {
            System.out.printf("%-24s $ %,.0f\n", pedidoNombres.get(i), pedidoPrecios.get(i));
        }
        System.out.println("----------------------------------------");
        System.out.printf("%-24s $ %,.0f\n", "Subtotal:", subtotal);
        System.out.printf("%-24s $ %,.0f\n", "IVA (19%):", iva);
        System.out.printf("%-24s $ %,.0f\n", "TOTAL:", total);
        System.out.println("========================================");
        System.out.println("Gracias por su visita! Vuelva pronto :)");

        ventasTotales += total;
        clientesAtendidos++;

        pedidoNombres.clear();
        pedidoPrecios.clear();
    }

    // ══════════════════════════════════════════════════════════
    //  ADMIN
    // ══════════════════════════════════════════════════════════
    static void menuAdmin() {
        System.out.print("\nClave de administrador: ");
        if (!sc.nextLine().equals(CLAVE_ADMIN)) {
            System.out.println("Clave incorrecta.");
            return;
        }

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- PANEL ADMIN ---");
            System.out.println("1. Ver productos");
            System.out.println("2. Surtir stock");
            System.out.println("3. Cambiar precio");
            System.out.println("4. Reporte de ventas");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");
            String op = sc.nextLine();
            switch (op) {
                case "1" -> verProductos();
                case "2" -> surtirStock();
                case "3" -> cambiarPrecio();
                case "4" -> reporteVentas();
                case "0" -> salir = true;
                default  -> System.out.println("Opcion no valida.");
            }
        }
    }

    static void verProductos() {
        System.out.println("\n--- TODOS LOS PRODUCTOS ---");
        System.out.printf("%-3s | %-22s | %-14s | %-10s | %s\n", "ID", "Nombre", "Categoria", "Precio", "Stock");
        System.out.println("----------------------------------------------------------------");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.printf("%-3d | %-22s | %-14s | $%-9.0f | %d\n",
                (i + 1), nombres.get(i), categorias.get(i), precios.get(i), stock.get(i));
        }
    }

    static void surtirStock() {
        verProductos();
        System.out.print("ID del producto: ");
        try {
            int i = Integer.parseInt(sc.nextLine()) - 1;
            if (i < 0 || i >= nombres.size()) { System.out.println("ID invalido."); return; }
            System.out.print("Cantidad a agregar: ");
            int cantidad = Integer.parseInt(sc.nextLine());
            stock.set(i, stock.get(i) + cantidad);
            System.out.println("Stock actualizado: " + stock.get(i) + " unidades.");
        } catch (Exception e) {
            System.out.println("Entrada invalida.");
        }
    }

    static void cambiarPrecio() {
        verProductos();
        System.out.print("ID del producto: ");
        try {
            int i = Integer.parseInt(sc.nextLine()) - 1;
            if (i < 0 || i >= nombres.size()) { System.out.println("ID invalido."); return; }
            System.out.print("Nuevo precio: $");
            double nuevoPrecio = Double.parseDouble(sc.nextLine());
            precios.set(i, nuevoPrecio);
            System.out.println("Precio actualizado.");
        } catch (Exception e) {
            System.out.println("Entrada invalida.");
        }
    }

    static void reporteVentas() {
        System.out.println("\n--- REPORTE DEL DIA ---");
        System.out.println("Clientes atendidos: " + clientesAtendidos);
        System.out.printf("Ventas totales:     $ %,.0f\n", ventasTotales);
    }
}