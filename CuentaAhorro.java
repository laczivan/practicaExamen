/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mexbank;

/**
 *
 * @author zunig
 */

public class CuentaAhorro extends CuentaBase {
    
   
    private double totalInvertido;
    
    public CuentaAhorro(double apertura) {
        super(apertura);
        this.totalInvertido = 0;
    }
    
    public double invertir(double cantidad) {
        
        double rendimiento = 0;
        
        if (cantidad > 0) {
            if (cantidad <= montoActual) {
                montoActual -= cantidad;
                totalInvertido += cantidad;
                
                // se calcula el rendimiento de 10%
                rendimiento = cantidad*.10;
               return rendimiento;
    }
    
}

