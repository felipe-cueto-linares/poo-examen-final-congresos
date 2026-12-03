package co.edu.udec.poo.felipe.cueto.ui;

import co.edu.udec.poo.felipe.cueto.domain.model.Comite;
import co.edu.udec.poo.felipe.cueto.domain.model.Congresista;
import co.edu.udec.poo.felipe.cueto.domain.model.EstadoTrabajo;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;
import co.edu.udec.poo.felipe.cueto.domain.model.Trabajo;

import java.util.ArrayList;
import java.util.List;

public class MenuComites {
    private final Evento evento;
    private final Consola consola;

    public MenuComites(Evento evento, Consola consola) {
        this.evento = evento;
        this.consola = consola;
    }

    public void ejecutar() {
        int opcion;
        do {
            consola.mensaje("");
            consola.mensaje("=== COMITES ===");
            consola.mensaje("1. Ver miembros del comite de seleccion");
            consola.mensaje("2. Agregar miembro al comite de seleccion");
            consola.mensaje("3. Ver miembros del comite organizador");
            consola.mensaje("4. Agregar miembro al comite organizador");
            consola.mensaje("5. Evaluar un trabajo (seleccionar o rechazar)");
            consola.mensaje("0. Volver");
            opcion = consola.leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> verMiembros(evento.getComiteSeleccion());
                case 2 -> agregarMiembro(evento.getComiteSeleccion());
                case 3 -> verMiembros(evento.getComiteOrganizador());
                case 4 -> agregarMiembro(evento.getComiteOrganizador());
                case 5 -> evaluar();
                case 0 -> {
                }
                default -> consola.mensaje("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void verMiembros(Comite comite) {
        consola.listar("Miembros de " + comite.getNombre(), comite.getMiembros());
    }

    private void agregarMiembro(Comite comite) {
        List<Congresista> disponibles = new ArrayList<>(evento.getCongresistas());
        disponibles.removeAll(comite.getMiembros());
        Congresista congresista = consola.elegir("Seleccione el congresista a agregar a " + comite.getNombre(), disponibles);
        if (congresista == null) {
            return;
        }
        comite.agregarMiembro(congresista);
        consola.mensaje("Miembro agregado: " + congresista.getNombreCompleto());
    }

    private void evaluar() {
        if (evento.getComiteSeleccion().getMiembros().isEmpty()) {
            consola.mensaje("El comite de seleccion no tiene miembros todavia.");
            return;
        }
        List<Trabajo> pendientes = new ArrayList<>();
        for (Trabajo trabajo : evento.getTrabajos()) {
            if (trabajo.getEstado() == EstadoTrabajo.ENVIADO) {
                pendientes.add(trabajo);
            }
        }
        Trabajo trabajo = consola.elegir("Trabajos pendientes de revision", pendientes);
        if (trabajo == null) {
            return;
        }
        consola.mensaje("1. Seleccionar para presentacion");
        consola.mensaje("2. Rechazar");
        int decision = consola.leerEntero("Decision: ");
        try {
            if (decision == 1) {
                evento.getComiteSeleccion().seleccionar(trabajo);
            } else if (decision == 2) {
                evento.getComiteSeleccion().rechazar(trabajo);
            } else {
                consola.mensaje("Decision no valida.");
                return;
            }
            consola.mensaje("Trabajo actualizado: " + trabajo);
        } catch (IllegalStateException | IllegalArgumentException e) {
            consola.mensaje("No se pudo evaluar: " + e.getMessage());
        }
    }
}