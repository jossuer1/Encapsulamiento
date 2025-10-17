public class MainVehiculo {
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("Hyoudai", "soneto", 180, 12345, "verde");

        System.out.println("Marca: " + v1.marca);

        // System.out.println(v1.codigoSeguridad); No se puede (es privado)

        // Intentar poner un color no permitido
        v1.setColor("negro"); // mostrará mensaje de error

        // Mostrar datos válidos
        v1.mostrar();
    }
}
