
package Interfaces;

public class PagoConPayPal implements PagoConDescuento{

    @Override
    public double aplicarDescuento(double monto) {
        return monto - (monto * 0.10);
    }

    @Override
    public void procesarPago(double monto) {
        double total = aplicarDescuento(monto);
        System.out.println("Valor total con descuento es: " + total);
        System.out.println("El pago fue correcto");
    }
    
}

