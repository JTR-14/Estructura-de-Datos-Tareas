
package Ejercicio02;


public class CallFrame {
    private String metodo;
    private String parametros;
    private String tiempoEstimado;
    
    public CallFrame(String metodo, String parametros, String tiempoEstimado){
        this.metodo = metodo;
        this.parametros = parametros;
        this.tiempoEstimado = tiempoEstimado;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public String getParametros() {
        return parametros;
    }

    public void setParametros(String parametros) {
        this.parametros = parametros;
    }

    public String getTiempoEstimado() {
        return tiempoEstimado;
    }

    public void setTiempoEstimado(String tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }
    
}
