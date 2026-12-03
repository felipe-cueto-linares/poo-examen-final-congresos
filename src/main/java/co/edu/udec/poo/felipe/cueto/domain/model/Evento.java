package co.edu.udec.poo.felipe.cueto.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Evento {
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private List<Congresista> congresistas = new ArrayList<>();
    private List<Trabajo> trabajos = new ArrayList<>();
    private List<Sesion> sesiones = new ArrayList<>();
    private List<Sala> salas = new ArrayList<>();
    private ComiteSeleccion comiteSeleccion;
    private ComiteOrganizador comiteOrganizador;

    public Evento(String nombre, LocalDate fechaInicio, LocalDate fechaFin, ComiteSeleccion comiteSeleccion, ComiteOrganizador comiteOrganizador) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del evento es obligatorio");
        }
        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException("Las fechas del evento no son validas");
        }
        if (comiteSeleccion == null || comiteOrganizador == null) {
            throw new IllegalArgumentException("Los comites son obligatorios");
        }
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.comiteSeleccion = comiteSeleccion;
        this.comiteOrganizador = comiteOrganizador;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public ComiteSeleccion getComiteSeleccion() {
        return comiteSeleccion;
    }

    public ComiteOrganizador getComiteOrganizador() {
        return comiteOrganizador;
    }

    public List<Congresista> getCongresistas() {
        return Collections.unmodifiableList(congresistas);
    }

    public List<Trabajo> getTrabajos() {
        return Collections.unmodifiableList(trabajos);
    }

    public List<Sesion> getSesiones() {
        return Collections.unmodifiableList(sesiones);
    }

    public List<Sala> getSalas() {
        return Collections.unmodifiableList(salas);
    }

    public void registrarCongresista(Congresista congresista) {
        if (congresista == null) {
            throw new IllegalArgumentException("El congresista no puede ser nulo");
        }
        if (buscarCongresistaPorCorreo(congresista.getCorreo()) != null) {
            throw new IllegalStateException("Ya existe un congresista registrado con ese correo");
        }
        congresistas.add(congresista);
    }

    public void enviarTrabajo(Trabajo trabajo) {
        if (trabajo == null) {
            throw new IllegalArgumentException("El trabajo no puede ser nulo");
        }
        for (Congresista autor : trabajo.getAutores()) {
            if (!congresistas.contains(autor)) {
                throw new IllegalStateException("Todos los autores deben estar registrados: " + autor.getNombreCompleto());
            }
        }
        trabajos.add(trabajo);
    }

    public void agregarSala(Sala sala) {
        if (sala == null) {
            throw new IllegalArgumentException("La sala no puede ser nula");
        }
        for (Sala existente : salas) {
            if (existente.getNombre().equalsIgnoreCase(sala.getNombre())) {
                throw new IllegalStateException("Ya existe una sala con ese nombre");
            }
        }
        salas.add(sala);
    }

    public void programarSesion(Sesion sesion) {
        if (sesion == null) {
            throw new IllegalArgumentException("La sesion no puede ser nula");
        }
        if (sesion.getFecha().isBefore(fechaInicio) || sesion.getFecha().isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fecha de la sesion esta fuera del evento");
        }
        if (sesion.getSala() != null) {
            for (Sesion existente : sesiones) {
                if (existente.getSala() == sesion.getSala()
                        && existente.getFecha().equals(sesion.getFecha())
                        && sesion.getHoraInicio().isBefore(existente.getHoraFin())
                        && sesion.getHoraFin().isAfter(existente.getHoraInicio())) {
                    throw new IllegalStateException("La sala ya esta ocupada en ese horario");
                }
            }
        }
        sesiones.add(sesion);
    }

    public Congresista buscarCongresistaPorCorreo(String correo) {
        if (correo == null) {
            return null;
        }
        for (Congresista congresista : congresistas) {
            if (congresista.getCorreo().equalsIgnoreCase(correo)) {
                return congresista;
            }
        }
        return null;
    }

    public List<Congresista> congresistasConTelefono() {
        List<Congresista> resultado = new ArrayList<>();
        for (Congresista congresista : congresistas) {
            if (congresista.tieneTelefono()) {
                resultado.add(congresista);
            }
        }
        return resultado;
    }

    public List<Trabajo> trabajosDeAutor(Congresista autor) {
        List<Trabajo> resultado = new ArrayList<>();
        for (Trabajo trabajo : trabajos) {
            if (trabajo.esAutor(autor)) {
                resultado.add(trabajo);
            }
        }
        return resultado;
    }

    public List<Trabajo> trabajosSeleccionados() {
        List<Trabajo> resultado = new ArrayList<>();
        for (Trabajo trabajo : trabajos) {
            if (trabajo.getEstado() == EstadoTrabajo.SELECCIONADO) {
                resultado.add(trabajo);
            }
        }
        return resultado;
    }

    public List<Sesion> sesionesDelDia(LocalDate fecha) {
        List<Sesion> resultado = new ArrayList<>();
        for (Sesion sesion : sesiones) {
            if (sesion.getFecha().equals(fecha)) {
                resultado.add(sesion);
            }
        }
        return resultado;
    }

    public List<Sesion> sesionesSinChairman() {
        List<Sesion> resultado = new ArrayList<>();
        for (Sesion sesion : sesiones) {
            if (sesion.getChairman() == null) {
                resultado.add(sesion);
            }
        }
        return resultado;
    }

    @Override
    public String toString() {
        return nombre + " (" + fechaInicio + " a " + fechaFin + ")";
    }
}