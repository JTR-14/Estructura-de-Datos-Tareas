/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio02;

/**
 *
 * @author USER
 */
public class ContarCifras {
    private int numero;

    public ContarCifras(int numero) {
        this.numero = numero;
    }
    
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    private int contarCifras(int numero){
        if(numero <10)
            return 1;
        else 
            return 1+contarCifras(numero/10);
    }
    public int contarCifras(){
        return contarCifras(numero);
    }
}
