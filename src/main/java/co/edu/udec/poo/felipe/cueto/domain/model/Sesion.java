package co.edu.udec.poo.felipe.cueto.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sesion {
    private String nombre;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private Sala sala;
    private Congresista chairman;
    private List<Presentacion> presentaciones = new ArrayList<>();

    public Sesion(String nombre, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la sesion es obligatorio");
        }
        if (fecha == null || horaInicio == null || horaFin == null) {
            throw new IllegalArgumentException("Fecha y horario son obligatorios");
        }
        if (!horaFin.isAfter(horaInicio)) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la de inicio");
        }
        this.nombre = nombre;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public Sala getSala() {
        return sala;
    }

    public Congresista getChairman() {
        return chairman;
    }

    public List<Presentacion> getPresentaciones() {
        return Collections.unmodifiableList(presentaciones);
    }

    public void asignarSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("La sala no puede ser nula");
        }
        this.sala = sala;
    }

    public void asignarChairman(Congresista chairman) {
        if (chairman == null) {
            throw new IllegalArgumentException("El chairman no puede ser nulo");
        }
        this.chairman = chairman;
    }

    public Presentacion agregarPresentacion(Trabajo trabajo, Congresista ponente) {
        for (Presentacion existente : presentaciones) {
            if (existente.getTrabajo() == trabajo) {
                throw new IllegalStateException("El trabajo ya esta asignado a esta sesion");
            }
        }
        Presentacion presentacion = new Presentacion(this, trabajo, ponente);
        presentaciones.add(presentacion);
        return presentacion;
    }

    public int cantidadTrabajos() {
        return presentaciones.size();
    }

    public List<Trabajo> getTrabajos() {
        List<Trabajo> trabajos = new ArrayList<>();
        for (Presentacion presentacion : presentaciones) {
            trabajos.add(presentacion.getTrabajo());
        }
        return trabajos;
    }

    @Override
    public String toString() {
        return nombre + " | " + fecha + " " + horaInicio + "-" + horaFin;
    }
}