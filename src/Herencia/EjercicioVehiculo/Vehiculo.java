package Herencia.EjercicioVehiculo;
import javax.swing.JOptionPane;

public class Vehiculo {
    protected String marca;
    protected int fecha;

    public Vehiculo(String marca, int fecha) {
        this.marca = marca;
        this.fecha = fecha;
    }

    public void mostrarInfo() {
        JOptionPane.showMessageDialog(null,
                "Vehículo\nMarca: " + marca + "\nAño: " + fecha);
    }
}
