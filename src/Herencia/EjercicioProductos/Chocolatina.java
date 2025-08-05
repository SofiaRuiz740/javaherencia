package Herencia.EjercicioProductos;
import javax.swing.JOptionPane;

public class Chocolatina extends Producto {
    protected double pesoGramos;

    public Chocolatina(String nombre, double precio, double pesoGramos) {
        super(nombre, precio);
        this.pesoGramos = pesoGramos;
    }

    @Override
    public void mostrarInfo() {
        JOptionPane.showMessageDialog(null,
                "Chocolatina: " + nombre + "\nPrecio: $" + precio + "\nPeso: " + pesoGramos + " gramos");
    }
}
