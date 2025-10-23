
package Interfaces;

public class PagoConTarjeta implements Pago{

    @Override
    public void procesarPago(double monto) {
        System.out.println("El moto total es: " + monto);
        System.out.println("El pago fue realizado con  éxito!");
    }
    
}
