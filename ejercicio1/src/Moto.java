public class Moto extends Vehiculo{
    private int cilindrada;

    public Moto(String marca, String modelo, int anio, double precio, int cilindrada){
        super(marca, modelo, anio, precio);
        if (cilindrada < 0)
            throw new IllegalArgumentException("La cilindrada no puede ser negativa.");
        this.cilindrada = cilindrada;

    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularImpuestoCirculacion() {
        if (cilindrada <= 250)
            return getPrecio() * 0.02;
        return getPrecio() * 0.04;
    }

    @Override
    public String toString(){
        return "CLASE MOTO"+super.toString()+
                "\nCilindrada: "+cilindrada;
    }
}
