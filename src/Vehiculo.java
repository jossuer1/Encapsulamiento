/*
En una aplicación de autos, necesitas crear
la clase Vehiculo. No todos los datos deben
tratarse igual: algunos pueden verse,
otros cambiarse y otros deben ocultarse.
Atributos del vehículo:

marca → pública (se puede ver directamente)
modelo → privada (requiere get y set)
velocidadMaxima → privada (solo lectura con get)
codigoSeguridad → privada (solo escritura con set)
color → privada (tiene get y set, solo acepta 'rojo', 'azul' o 'blanco')
Lo que tienes que hacer:

1. Crea la clase Vehiculo con esos atributos.
2. Define los métodos indicados (get o set según el caso).
3. En el constructor asigna velocidadMaxima.
4. En el main:
   - Muestra qué atributos puedes ver directamente.
   - Intenta leer codigoSeguridad (debe dar error).
   - Intenta poner un color no permitido.
   - Imprime los datos válidos del vehículo.

*/
public class Vehiculo {
    public String marca;
    private String modelo;
    private double velocidadmaxima;
    private int codigoSeguridad;
    private String color;

    public Vehiculo(String marca,String modelo,double velocidadmaxima,int codigoSeguridad,String color){
        this.marca=marca;
        setModelo(modelo);
        this.velocidadmaxima=velocidadmaxima;
        setCodigoSeguridad(codigoSeguridad);
        this.color=color;
    }

    public String getModelo(){
        return modelo;
    }
    public void setModelo(String modelo){
        this.modelo=modelo;
    }
     public double getVelocidadMaxima(){
        return velocidadmaxima;
     }
     public void setCodigoSeguridad(int codigo){
        this.codigoSeguridad=codigo;
     }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        //equalsIgnoreCase compara tanto en mayusculas como en minusculas
        if (color.equalsIgnoreCase("rojo") ||
                color.equalsIgnoreCase("azul") ||
                color.equalsIgnoreCase("blanco")) {
            this.color = color;
        } else {
            System.out.println("Error: color no permitido. Se asignará 'blanco' por defecto.");
            this.color = "blanco";
        }
    }

    public void mostrar() {
        System.out.println("Vehículo:");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + getModelo());
        System.out.println("Velocidad Máxima: " + getVelocidadMaxima());
        System.out.println("Color: " + getColor());
    }
}
