package ejercicio1;

public class PruebaPolimorfismo {
    public static void main(String[] args) {
        // POLIMORFISMO EN ACCIÓN: 
        // Usamos el tipo "Persona" como base, pero guardamos objetos diferentes.
        Persona persona = new Persona();
        Persona estudiante = new Estudiante();
        Persona profesor = new Profesor();

        System.out.println("--- Presentaciones ---");
        persona.presentarse();    // Llama al de Persona
        estudiante.presentarse(); // Llama al de Estudiante
        profesor.presentarse();   // Llama al de Profesor
    }
}