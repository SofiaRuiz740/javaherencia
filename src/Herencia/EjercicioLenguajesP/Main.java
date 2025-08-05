package Herencia.EjercicioLenguajesP;

public class Main {
    public static void main(String[] args) {
        Python python = new Python("Python", "Interpretado", false, "3.9");

        python.mostrarInfo();
        python.ejecutar();
    }
}
