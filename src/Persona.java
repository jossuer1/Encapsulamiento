/*
Estás creando un programa que guarda información de empleados.
Cada empleado tiene un nombre, una edad y una profesión.
No se deben guardar edades negativas ni dejar el nombre vacío.
Lo que tienes que hacer:
1. Crea una clase llamada Persona.
2. Declara los atributos nombre, edad y profesion como privados.
3. Crea los métodos setNombre(String), setEdad(int), setProfesion(String) y sus respectivos get.
   - setNombre debe verificar que el nombre no esté vacío.
   - setEdad solo acepta valores mayores que 0.
4. En el main, crea un objeto Persona, prueba asignando valores correctos e incorrectos.
5. Muestra los resultados con System.out.println.
 */
public class Persona {
    private String nombre;
    private int edad;
    private String profesion;

    // Constructor

    public Persona(String nombre, int edad, String profesion) {
        setNombre(nombre);
        setEdad(edad);
        setProfesion(profesion);
    }

    // Getter y Setter de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("Error: el nombre no puede estar vacío.");
            this.nombre = "Desconocido";
        }
    }

    // Getter y Setter de edad
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Error: la edad debe ser mayor que 0.");
            this.edad = 0;
        }
    }

    // Getter y Setter de profesión
    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }
}
