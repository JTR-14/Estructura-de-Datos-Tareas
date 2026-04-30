/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio01;

import javax.swing.JOptionPane;

    public class Division {
    private int dividendo;
    private int divisor;

    public Division(int dividendo, int divisor) {
        this.dividendo = dividendo;
        this.divisor = divisor;
    }

    public int getDividendo() {
        return dividendo;
    }

    public void setDividendo(int dividendo) {
        this.dividendo = dividendo;
    }

    public int getDivisor() {
        return divisor;
    }

    public void setDivisor(int divisor) {
        this.divisor = divisor;
    }

    private int calcularCociente(int a, int b) {
        if (a < b) {  
            return 0;
        } else {
            return 1 + calcularCociente(a - b, b);
        }
    }

    private int calcularResiduo(int a, int b) {
        if (a < b) {  
            return a;
        } else {
            return calcularResiduo(a - b, b);
        }
    }

    public int obtenerCociente() {
        if (divisor == 0) {
            JOptionPane.showMessageDialog(null, "El divisor no puede ser cero ", "ADVERTENCIA", 0);
        }
        return calcularCociente(dividendo, divisor);
    }

    public int obtenerResiduo() {
        if (divisor == 0) {
         JOptionPane.showMessageDialog(null, "El divisor no puede ser cero ", "ADVERTENCIA", 0);   
        }
        return calcularResiduo(dividendo, divisor);
    }
}


