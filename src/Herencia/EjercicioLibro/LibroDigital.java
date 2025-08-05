package Herencia.EjercicioLibro;

class LibroDigital extends Libro {
    private final double tamanoMB;

    public LibroDigital(String titulo, String autor, int fecha, double tamanoMB) {
        super(titulo, autor, fecha);
        this.tamanoMB = tamanoMB;
    }

    // Sobrescritura: mostrar info específica para libro digital
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tamaño del archivo (MB): " + tamanoMB);
    }
}
