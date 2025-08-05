package Herencia.EjercicioCuentaBancaria;

public class CuentaBancaria {
    protected String titular;
    protected double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = 0;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Deposito exitoso,el nuevo saldo es: " + saldo);
        } else {
            System.out.println("Monto incorrecto para el deposito");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso,el nuevo saldo es: " + saldo);
        } else {
            System.out.println("Monto incorrecto para el retiro o saldo insuficiente");
        }
    }
    public double obtenerSaldo (){
        return saldo;
    }

    public void mostrarInfo (){
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }
}

