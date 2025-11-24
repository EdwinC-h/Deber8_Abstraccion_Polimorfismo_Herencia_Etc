public class Main {
    public static void main(String[] args) {

        System.out.println("1) Probar crear producto con precio negativo:");
        try {
            Producto p = new ProductoElectronico("ELEC-0001", "TV", -100, 5, "Samsung", 12);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n2) Probar crear producto con código vacío:");
        try {
            Producto p = new ProductoRopa("", "Camisa", 20, 10, "M", "Algodón");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        Inventario inv = new Inventario("Tienda Edwin");

        // ---- 10 productos válidos (mix de tipos) ----
        Producto p1 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Laptop", 800, 5, "HP", 12);
        Producto p2 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Auriculares", 50, 20, "Sony", 6);

        Producto p3 = new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Leche", 1.20, 30, "2025-02-01", true);
        Producto p4 = new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Pan", 0.50, 50, "2024-12-12", false);

        Producto p5 = new ProductoRopa(Inventario.generarCodigo("ROP"), "Jeans", 25, 15, "L", "Algodón");
        Producto p6 = new ProductoRopa(Inventario.generarCodigo("ROP"), "Sudadera", 30, 8, "XL", "Poliéster");

        Producto p7 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Tablet", 200, 10, "Huawei", 12);
        Producto p8 = new ProductoAlimenticio(Inventario.generarCodigo("ALI"), "Queso", 3.50, 12, "2024-11-23", true);

        Producto p9 = new ProductoRopa(Inventario.generarCodigo("ROP"), "Gorra", 8, 25, "Única", "Algodón");
        Producto p10 = new ProductoRopa(Inventario.generarCodigo("ROP"), "Guantes", 6, 4, "M", "Lana");

        inv.agregarProducto(p1);
        inv.agregarProducto(p2);
        inv.agregarProducto(p3);
        inv.agregarProducto(p4);
        inv.agregarProducto(p5);
        inv.agregarProducto(p6);
        inv.agregarProducto(p7);
        inv.agregarProducto(p8);
        inv.agregarProducto(p9);
        inv.agregarProducto(p10);

        System.out.println("\n3) Realizar ventas exitosas:");
        try {
            System.out.println("Venta Laptop x2: $" + inv.venderProducto(p1.getCodigo(), 2));
            System.out.println("Venta Pan x5: $" + inv.venderProducto(p4.getCodigo(), 5));
        } catch (Exception e) {
            System.out.println("ERROR venta: " + e.getMessage());
        }

        System.out.println("\n4) Probar venta con cantidad negativa:");
        try {
            inv.venderProducto(p3.getCodigo(), -3);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n5) Probar venta con stock insuficiente:");
        try {
            inv.venderProducto(p10.getCodigo(), 100); // guantes stock 4
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n6) Probar búsqueda de producto inexistente:");
        try {
            inv.buscarPorCodigo("XXX-9999");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n7) Calcular valor total del inventario:");
        System.out.println("Valor total = $" + inv.calcularValorInventario());

        System.out.println("\n8) Listar productos con stock < 5:");
        for (Producto p : inv.listarProductosBajoStock(5)) {
            System.out.println(p);
        }

        System.out.println("\n9) Ordenar por precio:");
        inv.ordenarPorPrecio();
        for (Producto p : inv.getProductos()) {
            System.out.println(p.getCodigo() + " - $" + p.calcularPrecioFinal());
        }
    }
}
