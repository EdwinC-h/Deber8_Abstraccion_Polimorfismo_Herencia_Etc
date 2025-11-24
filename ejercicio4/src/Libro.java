public class Libro extends MaterialBiblioteca {
    private int numPaginas;
    private String editorial;
    private boolean esDigital;

    public Libro(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado, int numPaginas,
                 String editorial, boolean esDigital) {
        super(codigo, titulo, autor, anioPublicacion, estaPrestado);

        if (numPaginas <= 0) throw new IllegalArgumentException("Las paginas no pueden ser negativos. ");
        if (editorial == null || editorial.isEmpty()) throw new IllegalArgumentException("El editorial no puede estar vacio. ");

        this.numPaginas = numPaginas;
        this.editorial = editorial;
        this.esDigital = esDigital;
    }

    @Override
    public double calcularMultaPorRetraso(int dias) {
        if (dias < 0) throw new IllegalArgumentException("Los dias no pueden ser menores que 0.");
        return esDigital ? dias * 0.50 : dias * 1.00;
    }

    @Override
    public int calcularTiempoPrestamo() {
        return esDigital ? 7 : 15;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public boolean isEsDigital() {
        return esDigital;
    }

    public void setEsDigital(boolean esDigital) {
        this.esDigital = esDigital;
    }
}

