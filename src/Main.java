
public class Main {
    public static void main(String[] args) {
        // Ejemplo con datos válidos
        Persona p1 = new Persona("Carlos", 30, "Ingeniero");
        System.out.println("Nombre: " + p1.getNombre());
        System.out.println("Edad: " + p1.getEdad());
        System.out.println("Profesión: " + p1.getProfesion());
        System.out.println("----------------------------");

        // Ejemplo con datos inválidos
        Persona p2 = new Persona("", -5, "Doctor");
        System.out.println("Nombre: " + p2.getNombre());
        System.out.println("Edad: " + p2.getEdad());
        System.out.println("Profesión: " + p2.getProfesion());
    }
}

