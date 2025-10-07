/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mexbank;

/**
 *
 * @author zunig
 */
 

public class TarjetaDebito extends CuentaBase {
    
    public TarjetaDebito(double apertura) {
        super(apertura); //saldo inicial positivo
    }
    public boolean retirar(double cantidad) {
      
        boolean retiroCompletado = false;
        
        if (cantidad > 0) {
            if (cantidad <= montoActual) {
                montoActual -= cantidad;
                System.out.println("Retiro completao con exito: " +cantidad);
                System.out.println("saldo actual:" + montoActual);
                retiroCompletado = true;
            } else {
                System.out.println("Error, no cuenta con los fondos suficentes :(");
                System.out.println("Saldo disponible:" + montoActual);
                retiroCompletado = false;
            }
        } else {
            System.out.println("Error, la cantidad que desea retirar debe ser positiva");
            retiroCompletado = false;
        }
        
        return retiroCompletado; 
    }
    
    //metodo abstrcato
    public void mostrarInformacion() {
        System.out.println("Tarjeta de Debito ");
        System.out.println("saldo actual: " + montoActual);
        System.out.println("Limite de retiro diario: 5000 pesos");
    }
    
    public double consultarSaldo() {
        return montoActual; 
    }

    @Override
    public void mostrarInfo() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
