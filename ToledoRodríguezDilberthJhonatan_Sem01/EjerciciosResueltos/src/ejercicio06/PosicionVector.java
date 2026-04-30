/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio06;

import javax.swing.DefaultListModel;

/**
 *
 * @author USER
 */
public class PosicionVector {
    private int totalElementos;
    private double vector[];

    public PosicionVector() {
        totalElementos = 0;
        vector = new double[25];
    }
    public void agregar(double valor){
        if(totalElementos<vector.length){
            vector[totalElementos] = valor;
            totalElementos++;
        }        
    }
    public void mostrar(DefaultListModel modelo){
        modelo.removeAllElements();
        for(int i=0;i<totalElementos; i++)
            modelo.addElement(vector[i]);
    }

    public int getTotalElementos() {
        return totalElementos;
    }
    private int encontrarPosicion(double vector[], int posicion, double valor){
        if(posicion ==0)
            return -1;
        else if(vector[posicion-1]==valor)
            return posicion-1;
        else 
            return encontrarPosicion(vector, posicion-1, valor);
    }
    public int encontrarPosicion(double valor){
        return encontrarPosicion(vector, totalElementos, valor);
    }
}
