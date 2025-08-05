package Herencia.EjercicioProductos;
import javax.swing.JOptionPane;

public class Producto {
    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarInfo() {
        JOptionPane.showMessageDialog(null, "Producto: " + nombre + "\nPrecio: $" + precio);
    }
}
