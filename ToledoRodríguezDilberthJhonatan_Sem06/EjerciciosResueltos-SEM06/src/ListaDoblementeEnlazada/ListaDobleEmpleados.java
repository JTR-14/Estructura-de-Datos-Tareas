/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ListaDoblementeEnlazada;

import Ejercicio01.*;
import javax.swing.table.DefaultTableModel;

public class ListaDobleEmpleados extends ListaEnlazadaDoble<Empleados> {

    public void mostrarEnTablaAsc(DefaultTableModel modelo) {
        int n = contar();
        String[] titulos = {
            "CODIGO", "NOMBRE", "APELLIDO", "SEXO", "SUELDO"
        };
        Object[][] datos = new Object[n][5];
        NodoDoble<Empleados> p = primero;
        int i = 0;

        while (p != null) {
            Empleados emp = p.getInfo();

            datos[i][0] = emp.getCodigo();
            datos[i][1] = emp.getNombre();
            datos[i][2] = emp.getApellido();
            datos[i][3] = emp.getSexo();
            datos[i][4] = emp.getSueldo();

            p = p.getSig();
            i++;
        }

        modelo.setDataVector(datos, titulos);
    }

    public void mostrarEnTablaDes(DefaultTableModel modelo) {
        int n = contar();
        String[] titulos = {
            "CODIGO", "NOMBRE", "APELLIDO", "SEXO", "SUELDO"
        };
        Object[][] datos = new Object[n][5];
        NodoDoble<Empleados> p = ultimo;
        int i = 0;

        while (p != null) {
            Empleados emp = p.getInfo();

            datos[i][0] = emp.getCodigo();
            datos[i][1] = emp.getNombre();
            datos[i][2] = emp.getApellido();
            datos[i][3] = emp.getSexo();
            datos[i][4] = emp.getSueldo();

            p = p.getAnt();
            i++;
        }

        modelo.setDataVector(datos, titulos);
    }

    public double totalSueldos() {
        double total = 0.0;
        NodoDoble<Empleados> p = primero;
        while (p != null) {
            total = total + p.getInfo().getSueldo();
            p = p.getSig();
        }
        return total;
    }

    public NodoDoble<Empleados> mayorSueldo() {

        if (primero == null) {
            return null;
        }
        NodoDoble<Empleados> p = primero;
        NodoDoble<Empleados> nodoMayor = primero;
        double sueldoMayor = primero.getInfo().getSueldo();
        while (p != null) {
            double sueldoActual = p.getInfo().getSueldo();
            if (sueldoActual > sueldoMayor) {
                sueldoMayor = sueldoActual;
                nodoMayor = p;
            }
            p = p.getSig();
        }
        return nodoMayor;
    }
}
