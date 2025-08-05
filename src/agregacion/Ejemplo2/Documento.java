package agregacion.Ejemplo2;

public class Documento {
        private final String tipo;
        private final String numero;

        public Documento(String tipo, String numero) {
            this.tipo = tipo;
            this.numero = numero;
        }

        public String getInfo() {
            return tipo + ": " + numero;
        }
    }
