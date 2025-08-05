package Herencia.EjercicioLenguajesP;

public class Python extends LenguajeProgramacion {
    private final String version;

    public Python(String nombre, String tipo, boolean tipado, String version){
        super(nombre, tipo, tipado);
        this.version = version;
    }
    public String getVersion() {
        return version;
    }
    @Override
    public void ejecutar(){
        System.out.println("Ejecutando un script de Python... (usando el intérprete de Python)");
    }
    @Override
    public void mostrarInfo(){
            super.mostrarInfo();
            System.out.println("Famoso por su sintaxis sencilla.");
            System.out.println("Versión actual de Python: " + getVersion());
    }
}
