package co.edu.udec.poo.felipe.cueto.domain.model;

public class ComiteSeleccion extends Comite {

    public ComiteSeleccion(String nombre) {
        super(nombre);
    }

    public void seleccionar(Trabajo trabajo) {
        if (trabajo == null) {
            throw new IllegalArgumentException("El trabajo no puede ser nulo");
        }
        trabajo.seleccionar();
    }

    public void rechazar(Trabajo trabajo) {
        if (trabajo == null) {
            throw new IllegalArgumentException("El trabajo no puede ser nulo");
        }
        trabajo.rechazar();
    }
}