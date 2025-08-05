package agregacion.Ejemplo1;
/*
La agregación es una relación entre clases donde una clase
 contiene a otra como parte, pero ambas pueden existir por separado.
 */

public class Main {
    public static void main(String[] args) {
        Persona persona = new Persona("Carlos");

        persona.agregarDocumento(new Documento("DNI", "12345678"));
        persona.agregarDocumento(new Documento("Pasaporte", "AB12345"));
        persona.agregarDocumento(new Documento("Licencia", "L-99999"));

        persona.mostrarInfo();
    }
}