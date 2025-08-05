package Herencia.EjercicioLenguajesP;

public class LenguajeProgramacion {
    protected String nombre;
    protected String tipo; //puede ser compilado o interpretado
    protected boolean tipado;

    public LenguajeProgramacion(String nombre, String tipo, boolean tipado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.tipado = tipado;
    }
 // Metodo que muestra la informacion basica del lenguaje
public void mostrarInfo(){
    System.out.println("Nombre: " + nombre);
    System.out.println("Tipo: " + tipo);
    System.out.println("Tipado: " + (tipado ? "Estáticamente tipado" : "Dinámicamente tipado"));
}
// Metodo que debe ser sobreescrito por las clases
 public void ejecutar(){
        System.out.println("Ejecutando el lenguaje: " + nombre);
 }
}
