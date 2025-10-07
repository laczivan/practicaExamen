/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mexbank;

/**
 *
 * @author zunig
 */
public abstract class TarjetaCredito extends CuentaBase {
    
    public TarjetaCredito(double apertura) {
        //la tarjeta de credito tiene saldo negativo
        super(-apertura); 
    }
    
    public void sumarInteres() {
       
        double porcentajeInteres = 0.15; 
        double interes = Math.abs(montoActual)*porcentajeInteres;
        
        //aplicar interes
        montoActual -= interes; //se resta porque el saldo es negativo
        
        System.out.println("Interés del 15% aplicado: " + interes);
        System.out.println("Nueva deuda: " + Math.abs(montoActual));
    }
    
    @Override
    public void depositar(double cantidad) {
        if (cantidad>0) {
            montoActual += cantidad;
            System.out.println("Pago a tarjeta de credito: " +cantidad);
            if (montoActual>=0) {
                System.out.println("NO hay ningun problema :)");
            } else {
                System.out.println("Tiene una deuda de:" + Math.abs(montoActual));
            }
        } else {
            System.out.println("Error el pago debe ser positivo >:(");
        }
    }
    
    //metodo abstrcato
    public void mostrarInformacion() {
        System.out.println("Tarjeta de Crdito");
        System.out.println("Lmiite de credito: " +(getMontoActual()<0?Math.abs(getMontoActual()):"0"));
        System.out.println("Deuda actual: " + (getMontoActual()<0?Math.abs(getMontoActual()):"0"));
        System.out.println("Saldo disponible:" + (getMontoActual()<0?"0":getMontoActual()));
    }
    
    // metodo con retorno:
    public double calcularPagoMinimo() {
        return Math.abs(montoActual)*0.10; 
    }
}
