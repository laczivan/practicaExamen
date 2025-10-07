/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mexbank;

/**
 *
 * @author zunig
 */
public abstract class CuentaBase {

    protected double montoActual;

    public CuentaBase(double montoActual) {
        this.montoActual = montoActual;
    }
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            montoActual += cantidad;
            System.out.println("Depósito exitoso: $" + cantidad);
            System.out.println("Nuevo saldo: $" + montoActual);
        } else {
            System.out.println("Error: La cantidad a depositar debe ser positiva");
        }
    }
    public abstract void mostrarInfo();//metodo abstracto

    public double getMontoActual() {
        return montoActual;
    }

    public void setMontoActual(double montoActual) {
        this.montoActual = montoActual;
    }
  
    public String getTipoCuenta(){
        return "Cuenta base";
    }
    
}
