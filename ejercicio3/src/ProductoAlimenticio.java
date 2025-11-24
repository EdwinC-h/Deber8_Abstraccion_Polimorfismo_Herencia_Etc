public class ProductoAlimenticio extends Producto{
    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock, String fechaVencimiento, boolean requiereRefrigeracion){
        super(codigo, nombre, precioBase, stock);
        if (fechaVencimiento == null || fechaVencimiento.isEmpty())
            throw new IllegalArgumentException("La fecha de vencimiento no debe de estar vacio. ");

        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal(){
        return getPrecioBase();
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }

    public void setRequiereRefrigeracion(boolean requiereRefrigeracion) {
        this.requiereRefrigeracion = requiereRefrigeracion;
    }
}
