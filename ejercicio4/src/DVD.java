public class DVD extends MaterialBiblioteca {
    private int duracion;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int duracion,
               String genero, boolean sub) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);

        if (duracion <= 0) throw new IllegalArgumentException("La duracion no puede ser menor que 0. ");
        if (genero == null || genero.isEmpty()) throw new IllegalArgumentException("EL genero no debe estar vacio. ");

        this.duracion = duracion;
        this.genero = genero;
        this.tieneSubtitulos = sub;
    }

    @Override
    public double calcularMultaPorRetraso(int dias) {
        if (dias < 0) throw new IllegalArgumentException("Los dias no pueden ser negativos. ");
        return dias * 1.50;
    }

    public double calcularMultaPorRetraso(int dias, boolean esEstreno) {
        double base = calcularMultaPorRetraso(dias);
        return esEstreno ? base * 2 : base;
    }

    @Override
    public int calcularTiempoPrestamo() {
        return 3;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isTieneSubtitulos() {
        return tieneSubtitulos;
    }

    public void setTieneSubtitulos(boolean tieneSubtitulos) {
        this.tieneSubtitulos = tieneSubtitulos;
    }
}
