/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio04;

/**
 *
 * @author USER
 */
public class SumaNumerosPares {
    private int enesimo;

    public SumaNumerosPares(int enesimo) {
        this.enesimo = enesimo;
    }

    public int getEnesimo() {
        return enesimo;
    }

    public void setEnesimo(int enesimo) {
        this.enesimo = enesimo;
    }
    private int suma(int enesimo){
        if(enesimo ==1)
            return 2;
        else 
            return enesimo * 2 + suma(enesimo-1);
    }
    public int suma(){
        return suma(enesimo);
    }
}
