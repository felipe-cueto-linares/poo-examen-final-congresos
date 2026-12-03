package co.edu.udec.poo.felipe.cueto.domain.model;

public class Presentacion {
    private Sesion sesion;
    private Trabajo trabajo;
    private Congresista ponente;

    public Presentacion(Sesion sesion, Trabajo trabajo, Congresista ponente) {
        if (sesion == null || trabajo == null || ponente == null) {
            throw new IllegalArgumentException("Sesion, trabajo y ponente son obligatorios");
        }
        if (trabajo.getEstado() != EstadoTrabajo.SELECCIONADO) {
            throw new IllegalStateException("Solo se pueden presentar trabajos seleccionados");
        }
        if (!trabajo.esAutor(ponente)) {
            throw new IllegalArgumentException("El ponente debe ser coautor del trabajo");
        }
        this.sesion = sesion;
        this.trabajo = trabajo;
        this.ponente = ponente;
    }

    public Sesion getSesion() {
        return sesion;
    }

    public Trabajo getTrabajo() {
        return trabajo;
    }

    public Congresista getPonente() {
        return ponente;
    }
}