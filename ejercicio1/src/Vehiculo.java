public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    public Vehiculo(){

    }

    public Vehiculo(String modelo, String marca, int anio, double precio){
        if(marca == null || marca.isEmpty())
            throw new IllegalArgumentException("la marca no debe de estar vacia. ");
        if (modelo == null || modelo.isEmpty())
            throw new IllegalArgumentException("El modelo no debe de estar vacia.");
        if (anio < 1900 || anio >2025)
            throw new IllegalArgumentException("El año esta fuera del rango (1900 - 2025)");
        if (precio <= 0)
            throw new IllegalArgumentException("El precio es inválido");

        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public abstract double calcularImpuestoCirculacion();

    @Override
    public String toString(){
        return "\n=== DESCRIPCION DEL VEHICULO==="+
                "\nMarca: "+marca+
                "\nModelo: "+modelo+
                "\nAño de fabricación: "+anio+
                "\nPrecio del vehiculo: $"+precio;
    }
}
