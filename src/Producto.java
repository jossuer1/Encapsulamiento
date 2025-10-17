//Escenario:
//Un compañero hizo el siguiente código
// pero olvidó aplicar correctamente el encapsulamiento:
/*
Lo que tienes que hacer:
        1. Cambia los atributos a privados.
        2. Corrige los nombres de los métodos a getNombre() y setPrecio(double).
        3. Valida que el precio sea mayor a 0.
        4. Crea un método que muestre toda la información del producto.
        5. En el main, crea un objeto Producto y prueba con precios válidos e inválidos.
*/

class Producto {
    private double precio;
    private String nombre;

    public Producto(double precio,String nombre){
        setPrecio(precio);
        setNombre(nombre);
    }

    public double getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double p) {
        if (p > 0) {
            this.precio = p;
        } else {
            System.out.println("Error: El precio debe ser mayor que 0.");
            this.precio = 0;
        }
    }

    public void mostrar(){
        System.out.printf("Nombre: "+getNombre()+"\nPrecio: "+getPrecio());
    }
}
