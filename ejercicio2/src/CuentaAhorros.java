public class CuentaAhorros extends CuentaBancaria{
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres){
        super(numeroCuenta, titular, saldo);
        if(tasaInteres < 0 || tasaInteres > 1)
            throw new IllegalArgumentException("Tasa de interes fuera de rango (entre 0 y 1)");
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(int tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException{
        if (monto <= 0 )
            throw new MontoInvalidoException("El monto es invalido");
        if (getSaldo() - monto < 50)
            throw new SaldoInsuficienteException("Saldo quedaría por debajo del mínimo (50)");
        double total = 0;
        total = getSaldo() - monto;
        System.out.println(total);
    }

    public void aplicarInteres(){
        double interesAplicado = 0;
        interesAplicado = getSaldo() + (getSaldo() * tasaInteres);
        System.out.println(interesAplicado);
    }
}


