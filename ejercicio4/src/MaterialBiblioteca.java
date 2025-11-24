public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion, boolean estaPrestado){
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("El codigo no debe de estar vacio. ");
        if (titulo == null || titulo.isEmpty())
            throw new IllegalArgumentException("El titulo no debe de estar vacio. ");
        if(autor == null || autor.isEmpty())
            throw new IllegalArgumentException("EL autor no debe de estar vacio. ");
        if (anioPublicacion < 1000 || anioPublicacion > 2025)
            throw new IllegalArgumentException("El rango del año de publicacion no es valido (1000 - 2025)");

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.estaPrestado = false;
    }

    public abstract double calcularMultaPorRetraso(int diasRetraso);
    public abstract int calcularTiempoPrestamo();

    public void prestar(){
        if (estaPrestado)
            throw new MaterialNoDisponibleException("El material ya esta prestado");
        estaPrestado = true;
    }

    public double devolver(int diasRetraso){
        if (diasRetraso < 0)
            throw new IllegalArgumentException("Los dias de retraso no deben de ser negativos. ");
        estaPrestado = false;
        return calcularMultaPorRetraso(diasRetraso);
    }

    @Override
    public String toString(){
        return "=== INFORMACION DEL MATERIAL: "+titulo+
                "\nCodigo: "+codigo+
                "\nTitulo: "+titulo+
                "\nAutor: "+autor+
                "\nAño de publicacion: "+anioPublicacion+
                "\nEstado: "+(estaPrestado? "Prestado":"Disponible");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isEstaPrestado() {
        return estaPrestado;
    }

    public void setEstaPrestado(boolean estaPrestado) {
        this.estaPrestado = estaPrestado;
    }
}
