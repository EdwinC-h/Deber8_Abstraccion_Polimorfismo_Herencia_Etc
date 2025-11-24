import java.nio.channels.IllegalChannelGroupException;

public class CuentaInversion extends CuentaBancaria{
    private double montoMinimmo;
    private double rendimientoAnual;

    public CuentaInversion(){

    }

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double montoMinimmo, double rendimientoAnual){
        super(numeroCuenta, titular, saldo);
        if (montoMinimmo <= 0)
            throw new IllegalArgumentException("EL monto no puede ser invalido. ");
        if (rendimientoAnual < 0)
            throw new IllegalArgumentException("El rendimiento no puede ser negativo. ");

        this.montoMinimmo = montoMinimmo;
        this.rendimientoAnual = rendimientoAnual;
    }

    @Override
    public void depositar(double monto){
        if(monto < montoMinimmo)
            throw new MontoInvalidoException("El monto es menor al minimo permitido. ");
        double total = 0;
        total = getSaldo() - monto;
        System.out.println(total);
    }

    public double calcularRendimiento(){
        return getSaldo() * (rendimientoAnual/12);
    }

    public double calcularRendimiento(int meses){
        return getSaldo() * (rendimientoAnual/12) * meses;
    }
}
