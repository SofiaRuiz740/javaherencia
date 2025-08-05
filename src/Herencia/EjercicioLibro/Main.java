package Herencia.EjercicioLibro;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos datos para libro físico
        System.out.println("Ingrese datos del libro físico:");
        System.out.print("Título: ");
        String tituloFisico = scanner.nextLine();
        System.out.print("Autor: ");
        String autorFisico = scanner.nextLine();
        System.out.print("Año: ");
        int fechaFisico = scanner.nextInt();
        System.out.print("Número de páginas: ");
        int paginas = scanner.nextInt();
        scanner.nextLine();  // Limpiar buffer

        Libro libroFisico = new LibroFisico(tituloFisico, autorFisico, fechaFisico, paginas);

        // Pedimos datos para libro digital
        System.out.println("\nIngrese datos del libro digital:");
        System.out.print("Título: ");
        String tituloDigital = scanner.nextLine();
        System.out.print("Autor: ");
        String autorDigital = scanner.nextLine();
        System.out.print("Año: ");
        int fechaDigital = scanner.nextInt();
        System.out.print("Tamaño en MB: ");
        double tamanoMB = scanner.nextDouble();

        Libro libroDigital = new LibroDigital(tituloDigital, autorDigital, fechaDigital, tamanoMB);

        // Mostramos info usando polimorfismo
        System.out.println("\nInformación del libro físico:");
        libroFisico.mostrarInfo();

        System.out.println("\nInformación del libro digital:");
        libroDigital.mostrarInfo();

        scanner.close();
    }
}

