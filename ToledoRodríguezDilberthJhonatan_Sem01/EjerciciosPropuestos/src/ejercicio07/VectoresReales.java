/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio07;

import javax.swing.DefaultListModel;

/**
 *
 * @author USER
 */
public class VectoresReales {
    private double vector[];
    private int totalElementos;

    public VectoresReales() {
        vector = new double[10];
        totalElementos = 0;
        
    }
    public boolean agregarElemento(double valor){
        if(totalElementos<vector.length){
            vector[totalElementos] = valor;
            totalElementos++;
            return true;
        }
        else
            return false;
    }
    public double devolverElementos(int i){
        return vector[i];
    }
    public int numeroElementos(){
        return  totalElementos;
    }
    public void mostrarDatos(DefaultListModel modelo){
        int i;
        modelo.removeAllElements();
        for(i=0;i<totalElementos;i++){
            modelo.addElement(vector[i]);
        }
    }
    private double sumaVector(double x[], int n){
        if(n==0)
            return 0;
        else
            return x[n-1]+sumaVector(x,n-1);
    }
    public double sumaVector(){
        return sumaVector(vector, totalElementos);
    }
    private double calcularMayor(double x[], int n) {
        if (n == 1) {
            return x[0];
        } else {
            if (x[n - 1] > calcularMayor(x, n - 1)) {
                return x[n - 1];
            } else {
                return calcularMayor(x, n - 1);
            }
        }
    }

    public double calcularMayor() {
        return calcularMayor(vector, totalElementos);
    }

}
