package Herencia.EjercicioLibro;

public class LibroFisico extends Libro {
    private final int numPaginas;

    public LibroFisico(String titulo, String autor, int anio, int numPaginas) {
        super(titulo, autor, anio);
        this.numPaginas = numPaginas;
    }

    // Sobrescritura: mostrar info específica para libro físico
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de páginas: " + numPaginas);
    }
}
