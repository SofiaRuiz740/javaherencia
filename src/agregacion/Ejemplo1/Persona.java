package agregacion.Ejemplo1;
import java.util.ArrayList;
import java.util.List;

public class Persona {
    private final String nombre;
    private final List<Documento> documentos;  // lista → agregación uno a muchos

    public Persona(String nombre) {
        this.nombre = nombre;
        this.documentos = new ArrayList<>();
    }

    public void agregarDocumento(Documento doc) {
        documentos.add(doc);
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Documentos:");
        for (Documento doc : documentos) {
            System.out.println(" - " + doc.getInfo());
        }
    }
}
