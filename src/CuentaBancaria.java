/*
class CuentaBancaria {
    private double saldo = 0;
    private String titular;
}
Lo que tienes que hacer:
1. En el main, intenta escribir c.saldo = 500; y observa el error.
2. Crea los métodos:
   - depositar(double monto) → suma al saldo si el monto es positivo.
   - retirar(double monto) → resta del saldo solo si hay suficiente dinero.
   - getSaldo() → muestra el saldo actual.
3. Prueba diferentes casos: depósito válido, retiro válido, y retiro mayor al saldo.
4. Muestra los resultados.

*/

public class CuentaBancaria {
    private double saldo = 0;
    private String titular;

    public CuentaBancaria(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Error: El monto debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto debe ser mayor que 0.");
        } else if (monto > saldo) {
            System.out.println("Error: Fondos insuficientes. Saldo actual: " + saldo);
        } else {
            saldo -= monto;
            System.out.println("Retiro exitoso.\nNuevo saldo: " + saldo);
        }
    }

    public void mostrar() {
        System.out.println("\nTitular: " + titular + "\nSaldo actual: " + saldo + "\n");
    }
}
