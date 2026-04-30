/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio03;

public class SumaTerminoN {
    private int numero;

    public SumaTerminoN(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    private int sumaTerminos(int numero){
        if(numero ==0)
            return 0;
        else 
            return numero + sumaTerminos(numero-1);
    }
    public int sumaTerminos(){
        return sumaTerminos(numero);
    }
}
