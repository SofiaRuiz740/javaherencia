package Herencia.EjercicioCuentaBancaria;

public class cuentaCorriente extends CuentaBancaria {
    private double plataprestada;

    public cuentaCorriente(String titular, double saldo, double plataprestada) {
        super(titular, saldo);
        this.plataprestada = plataprestada;
    }

    public double getPlataprestada() {
        return plataprestada;
    }

    @Override
    public void retirar (double monto) {
        if (monto > 0 && (saldo + plataprestada) >= monto) {
            saldo -= monto;
            System.out.println("Retiro de cuenta corriente exitoso. Saldo actual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente o límite de crédito excedido.");
        }
    }
    public void aumentarLimiteCredito(double nuevoLimite) {
        if (nuevoLimite > plataprestada) {
            plataprestada = nuevoLimite;
            System.out.println("Nuevo límite de crédito establecido: " + plataprestada);
        } else {
            System.out.println("El nuevo límite de crédito debe ser mayor al actual.");
        }
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Límite de crédito: " + plataprestada);
    }
}
