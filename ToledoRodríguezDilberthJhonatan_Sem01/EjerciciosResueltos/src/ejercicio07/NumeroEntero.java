/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio07;

/**
 *
 * @author USER
 */
public class NumeroEntero {
    private int numero;

    public NumeroEntero(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    private boolean digitosIguales(int n) {
        n = Math.abs(n);
        if (n < 10) {
            return true;
        } else {
            int ultimo = n % 10;
            int penultimo = (n / 10) % 10;
            if (ultimo != penultimo) {
                return false;
            }
            return digitosIguales(n / 10);
        }
    }

    public boolean todosLosDigitosIguales() {
        return digitosIguales(numero);
    }
}

