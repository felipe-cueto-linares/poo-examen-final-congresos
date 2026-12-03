package co.edu.udec.poo.felipe.cueto.ui;

import co.edu.udec.poo.felipe.cueto.domain.model.Congresista;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;
import co.edu.udec.poo.felipe.cueto.domain.model.Presentacion;
import co.edu.udec.poo.felipe.cueto.domain.model.Sala;
import co.edu.udec.poo.felipe.cueto.domain.model.Sesion;
import co.edu.udec.poo.felipe.cueto.domain.model.Trabajo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class MenuSesiones {
    private final Evento evento;
    private final Consola consola;

    public MenuSesiones(Evento evento, Consola consola) {
        this.evento = evento;
        this.consola = consola;
    }

    public void ejecutar() {
        int opcion;
        do {
            consola.mensaje("");
            consola.mensaje("=== SALAS Y SESIONES ===");
            consola.mensaje("1. Registrar sala");
            consola.mensaje("2. Listar salas");
            consola.mensaje("3. Programar sesion");
            consola.mensaje("4. Listar sesiones");
            consola.mensaje("5. Listar sesiones de un dia");
            consola.mensaje("6. Asignar sala a una sesion");
            consola.mensaje("7. Asignar chairman a una sesion");
            consola.mensaje("8. Asignar trabajo seleccionado a una sesion");
            consola.mensaje("9. Ver detalle de una sesion");
            consola.mensaje("10. Listar sesiones sin chairman");
            consola.mensaje("0. Volver");
            opcion = consola.leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> registrarSala();
                case 2 -> consola.listar("Salas", evento.getSalas());
                case 3 -> programarSesion();
                case 4 -> consola.listar("Sesiones del evento", evento.getSesiones());
                case 5 -> listarPorDia();
                case 6 -> asignarSala();
                case 7 -> asignarChairman();
                case 8 -> asignarTrabajo();
                case 9 -> verDetalle();
                case 10 -> consola.listar("Sesiones sin chairman", evento.sesionesSinChairman());
                case 0 -> {
                }
                default -> consola.mensaje("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void registrarSala() {
        String nombre = consola.leerTexto("Nombre de la sala: ");
        String ubicacion = consola.leerTexto("Ubicacion: ");
        try {
            Sala sala = new Sala(nombre, ubicacion);
            evento.agregarSala(sala);
            consola.mensaje("Sala registrada: " + sala);
        } catch (IllegalArgumentException | IllegalStateException e) {
            consola.mensaje("No se pudo registrar la sala: " + e.getMessage());
        }
    }

    private void programarSesion() {
        String nombre = consola.leerTexto("Nombre de la sesion: ");
        LocalDate fecha = consola.leerFecha("Fecha de la sesion");
        LocalTime inicio = consola.leerHora("Hora de inicio");
        LocalTime fin = consola.leerHora("Hora de fin");
        try {
            Sesion sesion = new Sesion(nombre, fecha, inicio, fin);
            Sala sala = consola.elegir("Seleccione una sala (0 para dejarla sin sala)", evento.getSalas());
            if (sala != null) {
                sesion.asignarSala(sala);
            }
            evento.programarSesion(sesion);
            consola.mensaje("Sesion programada: " + sesion);
        } catch (IllegalArgumentException | IllegalStateException e) {
            consola.mensaje("No se pudo programar la sesion: " + e.getMessage());
        }
    }

    private void listarPorDia() {
        LocalDate fecha = consola.leerFecha("Dia a consultar");
        consola.listar("Sesiones del " + fecha, evento.sesionesDelDia(fecha));
    }

    private void asignarSala() {
        Sesion sesion = consola.elegir("Seleccione una sesion", evento.getSesiones());
        if (sesion == null) {
            return;
        }
        Sala sala = consola.elegir("Seleccione una sala", evento.getSalas());
        if (sala == null) {
            return;
        }
        if (hayConflicto(sesion, sala)) {
            consola.mensaje("La sala ya esta ocupada en ese horario.");
            return;
        }
        sesion.asignarSala(sala);
        consola.mensaje("Sala asignada: " + sala);
    }

    private boolean hayConflicto(Sesion sesion, Sala sala) {
        for (Sesion otra : evento.getSesiones()) {
            if (otra != sesion
                    && otra.getSala() == sala
                    && otra.getFecha().equals(sesion.getFecha())
                    && sesion.getHoraInicio().isBefore(otra.getHoraFin())
                    && sesion.getHoraFin().isAfter(otra.getHoraInicio())) {
                return true;
            }
        }
        return false;
    }

    private void asignarChairman() {
        Sesion sesion = consola.elegir("Seleccione una sesion", evento.getSesiones());
        if (sesion == null) {
            return;
        }
        Congresista chairman = consola.elegir("Seleccione el chairman", evento.getCongresistas());
        if (chairman == null) {
            return;
        }
        sesion.asignarChairman(chairman);
        consola.mensaje("Chairman asignado: " + chairman.getNombreCompleto());
    }

    private void asignarTrabajo() {
        Sesion sesion = consola.elegir("Seleccione una sesion", evento.getSesiones());
        if (sesion == null) {
            return;
        }
        List<Trabajo> disponibles = new ArrayList<>(evento.trabajosSeleccionados());
        for (Sesion otra : evento.getSesiones()) {
            disponibles.removeAll(otra.getTrabajos());
        }
        Trabajo trabajo = consola.elegir("Trabajos seleccionados sin sesion asignada", disponibles);
        if (trabajo == null) {
            return;
        }
        Congresista ponente = consola.elegir("Seleccione el ponente (debe ser autor del trabajo)", trabajo.getAutores());
        if (ponente == null) {
            return;
        }
        try {
            sesion.agregarPresentacion(trabajo, ponente);
            consola.mensaje("Trabajo asignado a la sesion con ponente " + ponente.getNombreCompleto());
        } catch (IllegalArgumentException | IllegalStateException e) {
            consola.mensaje("No se pudo asignar el trabajo: " + e.getMessage());
        }
    }

    private void verDetalle() {
        Sesion sesion = consola.elegir("Seleccione una sesion", evento.getSesiones());
        if (sesion == null) {
            return;
        }
        consola.mensaje("Sesion: " + sesion);
        consola.mensaje("Sala: " + (sesion.getSala() == null ? "sin sala asignada" : sesion.getSala()));
        consola.mensaje("Chairman: " + (sesion.getChairman() == null ? "sin chairman" : sesion.getChairman().getNombreCompleto()));
        consola.mensaje("Trabajos asignados: " + sesion.cantidadTrabajos());
        for (Presentacion presentacion : sesion.getPresentaciones()) {
            consola.mensaje("- " + presentacion.getTrabajo().getTitulo() + " | Ponente: " + presentacion.getPonente().getNombreCompleto());
        }
    }
}