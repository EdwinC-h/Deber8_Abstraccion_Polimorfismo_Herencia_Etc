public class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(){

    }

    public CuentaBancaria(String numeroCuenta, String titular, double saldo){
        if(numeroCuenta == null || numeroCuenta.isEmpty())
            throw new IllegalArgumentException("Numero de cuenta null o vacia. ");
        if(titular == null || titular.isEmpty())
            throw new IllegalArgumentException("El titular es null o esta vacio.");
        if(saldo < 0 )
            throw new IllegalArgumentException("El saldo no puede ser negativo. ");
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if(monto <= 0)
            throw new MontoInvalidoException("Monto invalido. ");
        this.saldo += monto;
        System.out.println(monto+"$ depositados.");
    }

    public void retirar(double monto) throws SaldoInsuficienteException {
        if(monto <= 0)
            throw new MontoInvalidoException("Monto invalido.");
        if(monto > saldo)
            throw new SaldoInsuficienteException("Saldo insuficiente. ");

        saldo -= monto;
    }

    @Override
    public String toString(){
        return "\n=== INFORMACION DE "+titular+" ==="+
                "\nNumero de cuenta: "+numeroCuenta+
                "\nTitular: "+titular+
                "\nSaldo: $"+saldo;
    }
}
