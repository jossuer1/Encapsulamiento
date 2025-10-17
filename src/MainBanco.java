public class MainBanco {
    public static void main(String[] args){
        CuentaBancaria c = new CuentaBancaria(100, "Josue");

        System.out.println("---- DEPÓSITO VÁLIDO ----");
        c.depositar(50);

        System.out.println("\n---- RETIRO VÁLIDO ----");
        c.retirar(80);

        System.out.println("\n---- RETIRO INVÁLIDO ----");
        c.retirar(200);

        System.out.println("\n---- ESTADO FINAL ----");
        c.mostrar();
        //c.saldo = 500; // saldo tiene acceso privado

    }
}
