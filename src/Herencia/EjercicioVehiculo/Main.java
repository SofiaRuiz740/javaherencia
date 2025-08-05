package Herencia.EjercicioVehiculo;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String marca = JOptionPane.showInputDialog("Ingrese la marca del carro:");
        int fecha = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año del carro:"));
        int puertas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de puertas:"));

        Carro miCarro = new Carro(marca, fecha, puertas);
        miCarro.mostrarInfo();
    }
}