package ejercicio3;

// Clase base
class ClaseBase {

    public void mostrarMensaje() {
        System.out.println("Mensaje desde la clase base.");
    }
}

// Clase derivada
class ClaseDerivada extends ClaseBase {

    /*
     * ERROR INTENCIONAL:
     * Este método NO sobrescribe al de la clase base porque
     * tiene una firma diferente (recibe un parámetro).
     * Si se descomenta @Override, Java generará error.
     */

    // @Override
    public void mostrarMensaje(String msg) {
        System.out.println("Mensaje modificado: " + msg);
    }

    /*
     * Mala práctica:
     * Este método sí sobrescribe correctamente al método
     * de la clase base, pero no usa @Override.
     * Aunque compila, puede causar errores difíciles de detectar.
     */

    public void mostrarMensaje() {
        System.out.println("Mensaje desde la clase derivada sin usar @Override.");
    }
}

// Clase principal
public class ErroresSobrescritura {

    public static void main(String[] args) {

        ClaseDerivada obj = new ClaseDerivada();

        obj.mostrarMensaje();
        obj.mostrarMensaje("Hola desde el método sobrecargado");
    }
}