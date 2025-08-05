package Herencia.EjercicioVehiculo;
import javax.swing.JOptionPane;

   public class Carro extends Vehiculo {
        private int puertas;

        public Carro(String marca, int fecha, int puertas) {
            super(marca, fecha); // Llama al constructor de Vehiculo
            this.puertas = puertas;
        }

        @Override
        public void mostrarInfo() {
            JOptionPane.showMessageDialog(null,
                    "Carro\nMarca: " + marca + "\nAño: " + fecha + "\nPuertas: " + puertas);
        }
    }
