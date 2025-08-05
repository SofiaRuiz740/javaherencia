package agregacion.Ejemplo2;

public class Main {
    public static void main(String[] args) {
        Documento doc = new Documento("DNI", "12345678");
        Persona persona = new Persona("Carlos", doc);

        persona.mostrarInfo();
    }
}
