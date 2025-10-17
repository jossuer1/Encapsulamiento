public class ProductoMain {
    public static void main(String[] args){
        Producto p1 = new Producto(12.5,"teclado");
        System.out.print("Producto Correcto\n");
        p1.mostrar();
        System.out.print("\n---------------------\n");

        Producto p2 = new Producto(-321,"");
        System.out.print("\nProducto Incorrecto\n");
       p2.mostrar();

    }
}
