package Herencia.EjercicioLibro;

public class Libro {
        protected String titulo;
        protected String autor;
        protected int fecha ;

        public Libro(String titulo, String autor, int fecha) {
            this.titulo = titulo;
            this.autor = autor;
            this.fecha = fecha;
        }

        public void mostrarInfo() {
            System.out.println("Título: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Año: " +  fecha );
        }
    }