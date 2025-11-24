import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<MaterialBiblioteca> catalogo = new ArrayList<>();
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("EL nombre no puede estar vacio o nulo. ");
        this.nombre = nombre;
    }

    public static void validarCodigo(String codigo) throws CodigoInvalidoException {
        if (!codigo.matches("(LIB|REV|DVD)-\\d{3}"))
            throw new CodigoInvalidoException("Código inválido: " + codigo+
                                                "El codigo debe de tener el formato: LIB-XXX o REV-XXX o DVD-XXX");
    }

    public static String generarCodigoAleatorio(String tipo) {
        int num = (int)(Math.random() * 900) + 100;
        return tipo + "-" + num;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException {
        if (m == null) throw new NullPointerException("El materila es nulo. ");
        validarCodigo(m.getCodigo());
        catalogo.add(m);
    }

    public MaterialBiblioteca buscarMaterial(String codigo) {
        for (MaterialBiblioteca m : catalogo)
            if (m.getCodigo().equals(codigo))
                return m;
        throw new MaterialNoEncontradoException("El material no existe: " + codigo);
    }

    public void prestarMaterial(String codigo) {
        MaterialBiblioteca m = buscarMaterial(codigo);
        m.prestar();
    }

    public double devolverMaterial(String codigo, int diasRetraso) {
        MaterialBiblioteca m = buscarMaterial(codigo);
        return m.devolver(diasRetraso);
    }

    public void listarMaterialesDisponibles() {
        for (MaterialBiblioteca m : catalogo)
            if (!m.isEstaPrestado())
                System.out.println(m);
    }

    public void ordenarPorAnio() {
        for (int i = 0; i < catalogo.size(); i++) {
            for (int j = 0; j < catalogo.size() - 1; j++) {
                if (catalogo.get(j).getAnioPublicacion() > catalogo.get(j + 1).getAnioPublicacion()) {
                    MaterialBiblioteca temporal = catalogo.get(j);
                    catalogo.set(j, catalogo.get(j + 1));
                    catalogo.set(j + 1, temporal);
                }
            }
        }
    }

    public ArrayList<MaterialBiblioteca> getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(ArrayList<MaterialBiblioteca> catalogo) {
        this.catalogo = catalogo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

