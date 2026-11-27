package modelo;

public class Tarea {
    private String descripcion;
    private boolean completada; // true si está completa, false si está pendiente

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false; 
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    // Método indispensable para que funcione la opción 4
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    @Override
    public String toString() {
        return descripcion + " - [" + (completada ? "Completada" : "Pendiente") + "]";
    }
}