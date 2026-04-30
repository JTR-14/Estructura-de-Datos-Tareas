/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaDoblementeEnlazada;

import javax.swing.DefaultListModel;


public class ListaEnlazadaDoble<T> {

    NodoDoble<T> primero;
    NodoDoble<T> ultimo;

    public ListaEnlazadaDoble() {
        this.primero = null;
        this.ultimo = null;

    }

    public NodoDoble<T> getPrimero() {
        return primero;
    }

    public void setPrimero(NodoDoble<T> primero) {
        this.primero = primero;
    }

    public NodoDoble<T> getUltimo() {
        return ultimo;
    }

    public void setUltimo(NodoDoble<T> ultimo) {
        this.ultimo = ultimo;
    }

    public void insertarAlInicio(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);
        if (primero == null) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            nuevo.setSig(primero);
            primero.setAnt(nuevo);
            primero = nuevo;
        }
    }

    public void insertarAlFinal(T valor) {
        NodoDoble<T> nuevo = new NodoDoble<>(valor);
        if (primero == null) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            nuevo.setAnt(ultimo);
            ultimo.setSig(nuevo);
            ultimo = nuevo;
        }
    }

    public boolean esVacia() {
        if (primero == null && ultimo == null) {
            return true;
        }
        return false;
    }

    public int contar() {
        int contador = 0;
        NodoDoble<T> p = primero;
        while (p != null) {
            contador++;
            p = p.getSig();
        }
        return contador;
    }

    public void mostrarHaciaAdelante(DefaultListModel modelo) {
        modelo.removeAllElements();
        NodoDoble<T> p = primero;
        while (p != null) {
            modelo.addElement(p.getInfo());
            p = p.getSig();
        }
    }

    public void mostrarHaciaAtras(DefaultListModel modelo) {
        modelo.removeAllElements();
        NodoDoble<T> p = ultimo;
        while (p != null) {
            modelo.addElement(p.getInfo());
            p = p.getAnt();
        }
    }

    public NodoDoble<T> buscar(T datoBuscado) {
        NodoDoble<T> p = primero;
        while (p != null) {
            if (p.getInfo().equals(datoBuscado)) {
                return p;
            }
            p = p.getSig();
        }
        return null;
    }

    public boolean eliminar(T dato) {
        if (primero == null) {
            return false;
        }
        if (primero.getInfo().equals(dato)) {
            if (primero.getSig() == null) {
                primero = null;
                ultimo = null;
            } else {
                primero = primero.getSig();
                primero.setAnt(null);
            }
            return true;
        } else {
            NodoDoble<T> p = primero.getSig();
            while (p != null && !p.getInfo().equals(dato)) {
                p = p.getSig();
            }
            if (p != null) {
                if (p == ultimo) {
                    ultimo = ultimo.getAnt();
                    ultimo.setSig(null);
                } else {
                    p.getAnt().setSig(p.getSig());
                    p.getSig().setAnt(p.getAnt());
                }
                return true;
            } else {
                return false;
            }
        }
    }


    
}
