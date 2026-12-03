package co.edu.udec.poo.felipe.cueto.domain.model;

import java.time.LocalDate;

public class Congresista {
    private String nombre;
    private String primerApellido;
    private String institucion;
    private String correo;
    private String telefonoMovil;
    private LocalDate fechaRegistro;

    public Congresista(String nombre, String primerApellido, String institucion, String correo, String telefonoMovil, LocalDate fechaRegistro) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (primerApellido == null || primerApellido.isBlank()) {
            throw new IllegalArgumentException("El primer apellido es obligatorio");
        }
        if (institucion == null || institucion.isBlank()) {
            throw new IllegalArgumentException("La institucion es obligatoria");
        }
        if (correo == null || !correo.contains("@") || correo.startsWith("@") || correo.endsWith("@")) {
            throw new IllegalArgumentException("El correo no es valido");
        }
        this.nombre = nombre;
        this.primerApellido = primerApellido;
        this.institucion = institucion;
        this.correo = correo;
        this.telefonoMovil = (telefonoMovil == null || telefonoMovil.isBlank()) ? null : telefonoMovil;
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public String getInstitucion() {
        return institucion;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean tieneTelefono() {
        return telefonoMovil != null;
    }

    public String getNombreCompleto() {
        return nombre + " " + primerApellido;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " | " + institucion + " | " + correo + " | " + (tieneTelefono() ? telefonoMovil : "sin telefono");
    }
}