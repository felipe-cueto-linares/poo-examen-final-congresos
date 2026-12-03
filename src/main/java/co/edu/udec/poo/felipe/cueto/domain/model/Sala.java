package co.edu.udec.poo.felipe.cueto.domain.model;

public class Sala {
    private String nombre;
    private String ubicacion;

    public Sala(String nombre, String ubicacion) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la sala es obligatorio");
        }
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    @Override
    public String toString() {
        return nombre + " (" + ubicacion + ")";
    }
}