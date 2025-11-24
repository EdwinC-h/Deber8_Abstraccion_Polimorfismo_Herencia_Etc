public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;
    private String mesPublicacion;
    private boolean esEspecializada;

    public Revista(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int edicion,
                   String mes, boolean especializada) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);

        if (edicion <= 0) throw new IllegalArgumentException("La edicion no puede ser negativa");
        if (mes == null || mes.isEmpty()) throw new IllegalArgumentException("El mes esta vacio. ");

        this.numeroEdicion = edicion;
        this.mesPublicacion = mes;
        this.esEspecializada = especializada;
    }

    @Override
    public double calcularMultaPorRetraso(int dias) {
        if (dias < 0) throw new IllegalArgumentException("Los dias no pueden ser negativos. ");
        return esEspecializada ? dias * 2.0 : dias * 0.75;
    }

    @Override
    public int calcularTiempoPrestamo() {
        return esEspecializada ? 5 : 7;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getMesPublicacion() {
        return mesPublicacion;
    }

    public void setMesPublicacion(String mesPublicacion) {
        this.mesPublicacion = mesPublicacion;
    }

    public boolean isEsEspecializada() {
        return esEspecializada;
    }

    public void setEsEspecializada(boolean esEspecializada) {
        this.esEspecializada = esEspecializada;
    }
}

