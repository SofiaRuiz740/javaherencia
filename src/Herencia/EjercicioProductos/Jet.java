package Herencia.EjercicioProductos;
import javax.swing.JOptionPane;

public class Jet extends Chocolatina{
        private final String sabor;

        public Jet(String nombre, double precio, double pesoGramos, String sabor) {
            super(nombre, precio, pesoGramos);
            this.sabor = sabor;
        }

        @Override
        public void mostrarInfo() {
            JOptionPane.showMessageDialog(null,
                    "Jet: " + nombre + "\nPrecio: $" + precio + "\nPeso: " + pesoGramos + " gramos" +
                            "\nSabor: " + sabor);
        }
    }

