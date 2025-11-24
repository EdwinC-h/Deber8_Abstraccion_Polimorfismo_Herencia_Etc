public class Main {
    public static void main(String[] args) {
        // Pruebas de errores
        try {
            Vehiculo v = new Auto("Toyota", "Corolla", 1800, 15000);
        } catch (Exception e) {
            System.out.println("ERROR año: " + e.getMessage());
        }

        try {
            Vehiculo v = new Moto("Yamaha", "R6", 2020, -8000, 600);
        } catch (Exception e) {
            System.out.println("ERROR precio: " + e.getMessage());
        }

        Concesionaria c = new Concesionaria();

        // Probar total impuestos con lista vacía
        try {
            c.calcularTotalImpuestos();
        } catch (Exception e) {
            System.out.println("ERROR inventario vacío: " + e.getMessage());
        }

        // Agregar vehículos válidos
        c.agregarVehiculo(new Auto("Kia", "Rio", 2020, 12000));
        c.agregarVehiculo(new Auto("Chevrolet", "Spark", 2019, 9000, 2));
        c.agregarVehiculo(new Moto("Honda", "CBR", 2022, 8000, 600));
        c.agregarVehiculo(new Moto("Suzuki", "GN", 2021, 3000, 150));
        c.agregarVehiculo(new Camion("Volvo", "FH", 2018, 50000, 20));
        c.agregarVehiculo(new Camion("Mercedes", "Actros", 2020, 60000, 30));

        System.out.println("\nTotal impuestos: " + c.calcularTotalImpuestos());
        System.out.println("\nVehículo más caro: " + c.obtenerVehiculoMasCaro());

        c.ordenarPorPrecio();
        System.out.println("\nInventario ordenado:");
        for (Vehiculo v : c.getInventario())
            System.out.println(v);
    }
}
