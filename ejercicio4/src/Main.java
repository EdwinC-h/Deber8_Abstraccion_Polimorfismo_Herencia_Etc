public class Main {
    public static void main(String[] args) {

        System.out.println("1) Material con título vacío:");
        try {
            MaterialBiblioteca m = new Libro("LIB-101", "", "Autor", 2000,true ,100, "Planeta", false);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n2) Material con año < 1000:");
        try {
            MaterialBiblioteca m = new Revista("REV-102", "Historia", "Pedro", 500, false,10, "Enero", false);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        Biblioteca b = new Biblioteca("Biblioteca EPN");

        System.out.println("\n3) Agregar material con código inválido:");
        try {
            MaterialBiblioteca m = new DVD("XXX-999", "Pelicula", "Director", 2010,  true,120, "Acción", true);
            b.agregarMaterial(m);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // ---- 8 materiales válidos ----
        MaterialBiblioteca m1 = new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "POO Avanzado", "Luis", 2020, true,350, "Sigma", false);
        MaterialBiblioteca m2 = new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Digital Future", "Ana", 2022,  false,200, "Tech", true);

        MaterialBiblioteca m3 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Ciencia Hoy", "Carlos", 2019, false ,5, "Julio", false);
        MaterialBiblioteca m4 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Ingeniería Pro", "Marco", 2021, true,7, "Marzo", true);

        MaterialBiblioteca m5 = new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "Matrix", "Edward", 1999, true,130, "Sci-Fi", true);
        MaterialBiblioteca m6 = new DVD(Biblioteca.generarCodigoAleatorio("DVD"), "Avatar", "Antnonny", 2009, false,160, "Acción", false);

        MaterialBiblioteca m7 = new Libro(Biblioteca.generarCodigoAleatorio("LIB"), "Matemáticas", "Jhon", 2018, false,500, "EduBooks", false);
        MaterialBiblioteca m8 = new Revista(Biblioteca.generarCodigoAleatorio("REV"), "Robótica", "Newton", 2023, false,12, "Abril", true);

        try {
            b.agregarMaterial(m1);
            b.agregarMaterial(m2);
            b.agregarMaterial(m3);
            b.agregarMaterial(m4);
            b.agregarMaterial(m5);
            b.agregarMaterial(m6);
            b.agregarMaterial(m7);
            b.agregarMaterial(m8);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n4) Realizar 4 préstamos exitosos:");
        try {
            b.prestarMaterial(m1.getCodigo());
            b.prestarMaterial(m3.getCodigo());
            b.prestarMaterial(m5.getCodigo());
            b.prestarMaterial(m6.getCodigo());
            System.out.println("Préstamos realizados.");
        } catch (Exception e) {
            System.out.println("ERROR préstamo: " + e.getMessage());
        }

        System.out.println("\n5) Préstamo de material ya prestado:");
        try {
            b.prestarMaterial(m1.getCodigo());
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n6) Buscar material inexistente:");
        try {
            b.buscarMaterial("LIB-999");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n7) Devolver 2 materiales con multa:");
        System.out.println("Multa 1: $" + b.devolverMaterial(m3.getCodigo(), 4));
        System.out.println("Multa 2: $" + b.devolverMaterial(m5.getCodigo(), 2));

        System.out.println("\n8) Materiales disponibles:");
        b.listarMaterialesDisponibles();

        System.out.println("\n9) Materiales ordenados por año:");
        b.ordenarPorAnio();
        for (MaterialBiblioteca material : b.getCatalogo())
            System.out.println(material);
    }
}
