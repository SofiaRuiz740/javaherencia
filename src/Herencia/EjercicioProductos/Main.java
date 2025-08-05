package Herencia.EjercicioProductos;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto:");
            double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio:"));
            double peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso en gramos:"));
            String sabor = JOptionPane.showInputDialog("Ingrese el sabor:");

            Jet jet = new Jet(nombre, precio, peso, sabor);
            jet.mostrarInfo();
        }
    }