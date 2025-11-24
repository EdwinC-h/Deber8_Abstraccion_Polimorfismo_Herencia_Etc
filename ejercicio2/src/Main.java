public class Main {
    public static void main(String[] args) {

        System.out.println("\n1) Probar crear cuenta con titular vacío:");
        try {
            CuentaBancaria c = new CuentaBancaria("12345", "", 100);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n2) Probar crear cuenta con saldo negativo:");
        try {
            CuentaBancaria c = new CuentaBancaria("22222", "Mario", -50);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        Banco banco = new Banco("Banco POO");

        // 6 cuentas válidas (2 ahorros, 2 corriente, 2 inversión)
        CuentaAhorros a1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Edwin", 300, 0.05);
        CuentaAhorros a2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Maria", 500, 0.03);

        CuentaCorriente cc1 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Luis", 200, 150);
        CuentaCorriente cc2 = new CuentaCorriente(Banco.generarNumeroCuenta(), "Jose", 1000, 500);

        CuentaInversion inv1 = new CuentaInversion(Banco.generarNumeroCuenta(), "Ana", 800, 50, 0.10);
        CuentaInversion inv2 = new CuentaInversion(Banco.generarNumeroCuenta(), "Pedro", 2000, 100, 0.15);

        banco.abrirCuenta(a1);
        banco.abrirCuenta(a2);
        banco.abrirCuenta(cc1);
        banco.abrirCuenta(cc2);
        banco.abrirCuenta(inv1);
        banco.abrirCuenta(inv2);

        System.out.println("\n3) Realizar depósitos:");
        a1.depositar(100);
        cc2.depositar(300);
        System.out.println("Depósitos realizados.");

        System.out.println("\n4) Realizar retiros válidos:");
        try {
            a2.retirar(100);
            cc1.retirar(50);
            System.out.println("Retiros realizados.");
        } catch (Exception e) {
            System.out.println("ERROR retiro: " + e.getMessage());
        }

        System.out.println("\n5) Probar retiro con saldo insuficiente:");
        try {
            a1.retirar(10000);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n6) Probar transferencia exitosa:");
        try {
            banco.transferir(a2.getNumeroCuenta(), cc1.getNumeroCuenta(), 50);
            System.out.println("Transferencia exitosa.");
        } catch (Exception e) {
            System.out.println("ERROR transferencia: " + e.getMessage());
        }

        System.out.println("\n7) Probar transferencia fallida (cuentas inexistentes o monto mayor):");
        try {
            banco.transferir("0000000000", a1.getNumeroCuenta(), 100);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\n8) Probar monto negativo (MontoInvalidoException):");
        try {
            cc1.depositar(-20);
        } catch (Exception e) {
            System.out.println("ERROR monto: " + e.getMessage());
        }

        System.out.println("\n9) Calcular saldo total del banco:");
        System.out.println("Saldo total = $" + banco.obtenerSaldoTotal());

        System.out.println("\n10) Aplicar intereses y probar CuentaInactivaException:");
        try {
            banco.aplicarInteresAhorros();
            System.out.println("Intereses aplicados.");
        } catch (Exception e) {
            System.out.println("ERROR interés: " + e.getMessage());
        }

        System.out.println("\n11) Ordenar por saldo:");
        banco.ordenarPorSaldo();
        for (CuentaBancaria c : banco.getCuentas())
            System.out.println(c);
    }
}
