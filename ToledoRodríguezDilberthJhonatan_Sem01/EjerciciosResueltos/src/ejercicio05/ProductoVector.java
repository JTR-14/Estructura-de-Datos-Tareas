/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio05;

import javax.swing.DefaultListModel;

/**
 *
 * @author USER
 */
public class ProductoVector {
    private int totalElementos;
    private double vector[];

    public ProductoVector() {
        totalElementos = 0;
        vector = new double[20];
    }
    public double devolverElementos(int indice){
        if(indice >0 || indice <=20)
            return vector[indice];
        else 
            return -1;
    }
    public int getTotalElementos() {
        return totalElementos;
    }
    public void agregar(double valor){
        if(totalElementos< vector.length){
            vector[totalElementos] = valor;
            totalElementos++;
        }
    }  
    public void mostrar(DefaultListModel modelo){
        modelo.removeAllElements();
        for(int i=0; i<totalElementos;i++){
            modelo.addElement(vector[i]);
        }
    }
    private double multiplicar(double v[], int n){
        if(n==0)
            return 1;
        else 
            return v[n-1]* multiplicar(v,n-1);
    }
    public double multiplicar(){
        return multiplicar(vector, totalElementos);
    }
}
