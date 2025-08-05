package Herencia.EjercicioCuentaBancaria;

public class CuentaAhorro extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorro(String titular, double saldo, double tasaInteres) {
        super(titular, saldo);
        this.tasaInteres = tasaInteres;
    }
//@Override para sobrescribir métodos de manera correcta,
    @Override
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            System.out.println("Retiro de cuenta de ahorros exitoso. Saldo actual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente o monto inválido para retiro de ahorros.");
        }
    }
    public void aplicarInteres () {
        saldo += saldo * tasaInteres / 100;
        System.out.println("Interés aplicado. Saldo actual: " + saldo);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tasa de interés: " + tasaInteres + "%");
    }
}



