public class ProductoElectronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock, String marca, int garantiaMeses){
        super(codigo, nombre, precioBase, stock);
        if(marca == null || marca.isEmpty())
            throw new IllegalArgumentException("La marca no puede estar vacia.");
        if (garantiaMeses <= 0)
            throw new IllegalArgumentException("Los meses de garantia deben ser mayores que 0.");

        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal(){
        return getPrecioBase() * 1.12;
    }

    public boolean aplicarGarantia(){
        return garantiaMeses == 12;
    }

    public double aplicarGarantia(int mesesExtras){
        if (mesesExtras <= 0)
            throw new IllegalArgumentException("Los meses extras no pueden ser menores que cero.");
        return mesesExtras * getPrecioBase();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }
}
