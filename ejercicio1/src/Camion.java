public class Camion extends Vehiculo{
    private double capacidadCarga;

    public Camion(String marca, String modelo, int anio, double precio, double capacidadCarga){
        super(marca, modelo, anio, precio);
        if(capacidadCarga < 0 )
            throw new IllegalArgumentException("La capacidad de la carga no debe ser negativa.");
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public double calcularImpuestoCirculacion(){
        return (getPrecio() * 0.80)+(capacidadCarga * 50);
    }

    @Override
    public String toString(){
        return "CLASE CAMION"+super.toString()+
                "\nCapacidad de carga: "+capacidadCarga;
    }
}
