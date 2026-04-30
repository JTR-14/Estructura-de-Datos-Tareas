/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio08;

public class CuadradoSucesivo {
    private double lado;
    private int n;

    public CuadradoSucesivo(double lado, int n) {
        
        this.lado = lado;
        this.n = n;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    private double sumaPerimetros(double ladoActual, int restantes) {
        if (restantes == 0) {
            return 0.0;
        } else {
            double perimetroActual = 4.0 * ladoActual;
            double siguienteLado = ladoActual / Math.sqrt(2.0);
            return perimetroActual + sumaPerimetros(siguienteLado, restantes - 1);
        }
    }

    public double calcularSumaPerimetros() {
        double suma =sumaPerimetros(lado, n);
        return Math.round(suma*100.0) / 100.0 ;
    }
}
