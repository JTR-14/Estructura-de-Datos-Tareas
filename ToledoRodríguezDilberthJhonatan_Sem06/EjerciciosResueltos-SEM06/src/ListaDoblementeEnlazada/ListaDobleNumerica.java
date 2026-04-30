/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaDoblementeEnlazada;

import java.util.ArrayList;

import javax.swing.DefaultListModel;

public class ListaDobleNumerica extends ListaEnlazadaDoble<Integer> {

public void ordenar() {
    NodoDoble<Integer> p, q;
    int aux;
    p = primero;
    while (p.getSig() != null) {
        q = p.getSig();
        while (q != null) {
            if (p.getInfo() > q.getInfo()) {
                aux = p.getInfo();
                p.setInfo(q.getInfo());
                q.setInfo(aux);
            }
            q = q.getSig();
        }
        p = p.getSig();
    }
}
public ArrayList<Integer> llenarArrayList(){
    NodoDoble<Integer> p = primero;
    ArrayList<Integer> listaTemporal = new ArrayList<>();
    while(p != null){
        listaTemporal.add(p.getInfo());
        p = p.getSig();
    }
    return listaTemporal;
}
    public double mediana() {
        ordenar();
        ArrayList<Integer> datosOrdenados = llenarArrayList();
    
        int n = datosOrdenados.size();
        int mitad = n / 2;
        
        if (n % 2 != 0) {
            return datosOrdenados.get(mitad).doubleValue();
        } else {
            double centro1 = datosOrdenados.get(mitad - 1).doubleValue();
            double centro2 = datosOrdenados.get(mitad).doubleValue();
            return (centro1 + centro2) / 2.0;
        }
    }

    public double desviacionStandard() {
        int n = contar();
        if (n <= 1) {
            return 0.0;
        }

        double suma = 0.0;
        NodoDoble<Integer> p = primero;
        while (p != null) {
            suma += p.getInfo().doubleValue();
            p = p.getSig();
        }
        double media = suma / n;

        double sumaDiferenciasCuadradas = 0.0;
        p = primero;
        while (p != null) {
            double valor = p.getInfo().doubleValue();
            sumaDiferenciasCuadradas += Math.pow(valor - media, 2);
            p = p.getSig();
        }

        double varianza = sumaDiferenciasCuadradas / n;
        return Math.sqrt(varianza);
    }

    private boolean esPrimo(int numero) {
    if (numero <= 1) return false;
    
    for (int i = 2; i < numero; i++) { 
        if (numero % i == 0) {
            return false;
        }
    }
    
    return true;
}

    public void primos(DefaultListModel modelo) {
        NodoDoble<Integer> p = primero;
        modelo.removeAllElements();
        while (p != null) {
            int numero = p.getInfo(); 
            if (esPrimo(numero)) 
                modelo.addElement(numero);
            p = p.getSig();
        }
    }

    public Integer menor() {
        if (primero == null) {
            return null;
        }
        
        Integer menor = primero.getInfo();
        NodoDoble<Integer> p = primero.getSig();

        while (p != null) {
            if (p.getInfo().compareTo(menor) < 0) {
                menor = p.getInfo();
            }
            p = p.getSig();
        }
        return menor;
    }
}
