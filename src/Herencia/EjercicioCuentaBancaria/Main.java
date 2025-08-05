package Herencia.EjercicioCuentaBancaria;

public class Main {
    public static void main(String[] args) {
        // Crear objetos de las clases hijas
        CuentaAhorro cuentaAhorro = new CuentaAhorro("Juan Pérez", 1000.0, 3.5);
        cuentaCorriente cuentaCorriente = new cuentaCorriente("María López", 500.0, 200.0);

        // Mostrar información de las cuentas
        cuentaAhorro.mostrarInfo();
        cuentaCorriente.mostrarInfo();

        // Depositar dinero
        cuentaAhorro.depositar(500.0);
        System.out.println("Saldo cuenta ahorro después de depositar: " + cuentaAhorro.obtenerSaldo());

        cuentaCorriente.depositar(300.0);
        System.out.println("Saldo cuenta corriente después de depositar: " + cuentaCorriente.obtenerSaldo());

        // Retirar dinero
        cuentaAhorro.retirar(200.0);
        System.out.println("Saldo cuenta ahorro después de retirar: " + cuentaAhorro.obtenerSaldo());

        cuentaCorriente.retirar(600.0);
        System.out.println("Saldo cuenta corriente después de retirar: " + cuentaCorriente.obtenerSaldo());

        // Aplicar interés en la cuenta de ahorros
        cuentaAhorro.aplicarInteres();
        System.out.println("Saldo cuenta ahorro después de aplicar interés: " + cuentaAhorro.obtenerSaldo());

        // Aumentar el límite de crédito de la cuenta corriente
        cuentaCorriente.aumentarLimiteCredito(300.0);
        System.out.println("Nuevo límite de crédito cuenta corriente: " + cuentaCorriente.getPlataprestada());
    }
}
