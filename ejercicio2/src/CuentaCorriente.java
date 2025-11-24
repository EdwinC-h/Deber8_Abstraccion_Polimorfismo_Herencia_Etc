public class CuentaCorriente extends CuentaBancaria {
    private double limiteCredito;

    public CuentaCorriente(String num, String titular, double saldo, double limiteCredito) {
        super(num, titular, saldo);

        if (limiteCredito < 0)
            throw new IllegalArgumentException("Límite de crédito inválido");

        this.limiteCredito = limiteCredito;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0)
            throw new MontoInvalidoException("Monto inválido");

        if (monto > getSaldo() + limiteCredito)
            throw new SaldoInsuficienteException("Excede el límite de crédito");
        double total = 0;
        total = getSaldo() - monto;
        System.out.println(total);
    }
}

