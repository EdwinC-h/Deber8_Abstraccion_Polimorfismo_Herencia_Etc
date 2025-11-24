import java.util.ArrayList;

public class Banco {
    private ArrayList<CuentaBancaria> cuentas = new ArrayList<>();
    private String nombre;

    public Banco(String nombre){
        if(nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("El nombre no debe de estar vacio. ");
        this.nombre = nombre;
    }

    public static String generarNumeroCuenta(){
        StringBuilder num = new StringBuilder();
        for (int i = 0; i < 10; i++)
            num.append((int)(Math.random()*10));
        return num.toString();
    }

    public void abrirCuenta(CuentaBancaria cuenta){
        if(cuenta == null)
            throw new NullPointerException("La cuenta es null");
        cuentas.add(cuenta);
    }

    public void transferir(String origen, String destino, double monto) throws SaldoInsuficienteException{
        if(monto <= 0)
            throw new MontoInvalidoException("El monto no puede ser negativo ni cero. ");

        CuentaBancaria c1 = buscar(origen);
        CuentaBancaria c2 = buscar(destino);

        if (c1 == null || c2 == null)
            throw new IllegalArgumentException("Una de las cuentas no se encontro o no existe.");
        c1.retirar(monto);
        c2.depositar(monto);
    }

    private CuentaBancaria buscar(String numero) {
        for (CuentaBancaria c : cuentas)
            if (c.getNumeroCuenta().equals(numero))
                return c;
        return null;
    }

    public void aplicarInteresAhorros(){
        for (CuentaBancaria c: cuentas){
            if (c instanceof CuentaAhorros ahorro){
                if (ahorro.getSaldo() == 0)
                    throw new CuentaInactivaException("La cuenta no tiene saldo.");
                ahorro.aplicarInteres();
            }
        }
    }

    public double obtenerSaldoTotal(){
        if(cuentas.isEmpty())
            throw new IllegalStateException("El banco esta vacio xd.");

        double total = 0;
        for (CuentaBancaria c: cuentas)
            total += c.getSaldo();
        return total;
    }

    public void ordenarPorSaldo() {
        for (int i = 0; i < cuentas.size(); i++) {
            for (int j = 0; j < cuentas.size() - 1; j++) {
                if (cuentas.get(j).getSaldo() > cuentas.get(j + 1).getSaldo()) {
                    CuentaBancaria temp = cuentas.get(j);
                    cuentas.set(j, cuentas.get(j + 1));
                    cuentas.set(j + 1, temp);
                }
            }
        }
    }

    public ArrayList<CuentaBancaria> getCuentas() {
        return cuentas;
    }

    public void setCuentas(ArrayList<CuentaBancaria> cuentas) {
        this.cuentas = cuentas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
