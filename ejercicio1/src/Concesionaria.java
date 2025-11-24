
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Concesionaria {
    private ArrayList<Vehiculo> inventario = new ArrayList<>();

    public void setInventario(ArrayList<Vehiculo> inventario) {
        this.inventario = inventario;
    }

    public ArrayList<Vehiculo> getInventario(){
        return inventario;
    }

    public void agregarVehiculo(Vehiculo v){
        if(v == null )
            throw new NullPointerException("Vehiculo null");
        inventario.add(v);
    }

    public double calcularTotalImpuestos(){
        if(inventario.isEmpty())
            throw new IllegalStateException("El inventario esta vacio. ");

        double total = 0;
        for (Vehiculo v : inventario){
            total += v.calcularImpuestoCirculacion();
        }
        return total;
    }

    public Vehiculo obtenerVehiculoMasCaro(){
        if(inventario.isEmpty())
            throw new IllegalStateException("El inventario esta vacio. ");

        Vehiculo caro = inventario.get(0);
        for (Vehiculo v : inventario)
            if (v.getPrecio() > caro.getPrecio())
                caro = v;
        return caro;
    }

    public void ordenarPorPrecio(){
        Collections.sort(inventario, Comparator.comparing(Vehiculo::getPrecio));
    }
}
