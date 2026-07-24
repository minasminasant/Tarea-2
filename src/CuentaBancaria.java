public class CuentaBancaria{

    private String titular;
    private String numerodecuenta;
    private double saldo;

public CuentaBancaria(String titular, String numerodecuenta, double saldo){
    this.titular = titular;
    this.numerodecuenta = numerodecuenta;
    this.saldo = saldo;
}

    public void depositar(double monto){
        if (monto > 0) {
            saldo = saldo +monto;
        }
    }

    public boolean retirar(double monto){
        if (saldo >= monto){
            saldo = saldo - monto;
            return true;
        } 
        else {
            return false;
        }
    }

    public double ConsultarSaldo() {
        return saldo;
    }
}