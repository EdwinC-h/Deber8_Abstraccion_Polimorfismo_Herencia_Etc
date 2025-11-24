public class ProductoRopa extends Producto{
    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precioBase, int stock, String talla, String material){
        super(codigo, nombre, precioBase, stock);
        if (talla == null || talla.isEmpty())
            throw new IllegalArgumentException("La talla no puede estar vacia. ");
        if(material == null || material.isEmpty())
            throw new IllegalArgumentException("EL material debe de estar especificado. ");

        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal(){
        return getPrecioBase() * 1.12;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
