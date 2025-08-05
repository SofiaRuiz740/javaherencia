package agregacion.Ejemplo2;

public class Persona {
    private final String nombre;
    private final Documento documento; // Agregación uno a uno

    public Persona(String nombre, Documento documento) {
        this.nombre = nombre;
        this.documento = documento;
    }
    public void mostrarInfo() {
        System.out.println("Persona: " + nombre);
        System.out.println("Documento: " + documento.getInfo());
    }
}
