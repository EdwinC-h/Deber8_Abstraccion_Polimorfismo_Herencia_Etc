import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.isEmpty())
            throw new IllegalArgumentException("EL nombre no puede estar vacio. ");

        this.nombreTienda = nombreTienda;
    }

    public static String generarCodigo(String categoria) {
        int num = (int)(Math.random() * 9000) + 1000;
        return categoria + "-" + num;
    }

    public void agregarProducto(Producto p) {
        if (p == null) throw new NullPointerException("EL producto no puede estar en null.");
        productos.add(p);
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos)
            if (p.getCodigo().equals(codigo))
                return p;

        throw new ProductoNoEncontradoException("No existe el código: " + codigo);
    }

    public double venderProducto(String codigo, int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0)
            throw new IllegalArgumentException("La cantidad no puede ser negativo ni cero. ");

        Producto p = buscarPorCodigo(codigo);

        if (p.getStock() < cantidad)
            throw new StockInsuficienteException("El stock es insuficiente. ");

        p.reducirStock(cantidad);

        return p.calcularPrecioFinal() * cantidad;
    }

    public double calcularValorInventario() {
        if (productos.isEmpty())
            throw new IllegalStateException("El inventario esta vacio. ");

        double total = 0;
        for (Producto p : productos)
            total += p.calcularPrecioFinal() * p.getStock();
        return total;
    }

    public ArrayList<Producto> listarProductosBajoStock(int minimo) {
        ArrayList<Producto> lista = new ArrayList<>();
        for (Producto p : productos)
            if (p.getStock() < minimo)
                lista.add(p);
        return lista;
    }

    public void ordenarPorPrecio() {
        for (int i = 0; i < productos.size(); i++) {
            for (int j = 0; j < productos.size() - 1; j++) {
                if (productos.get(j).calcularPrecioFinal() > productos.get(j + 1).calcularPrecioFinal()) {
                    Producto temporal = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temporal);
                }
            }
        }
    }

    @Override
    public String toString() {
        String nom = "Inventario " + nombreTienda + ":\n";
        for (Producto p : productos)
          nom += p + "\n";
        return nom;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public String getNombreTienda() {
        return nombreTienda;
    }

    public void setNombreTienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }
}

