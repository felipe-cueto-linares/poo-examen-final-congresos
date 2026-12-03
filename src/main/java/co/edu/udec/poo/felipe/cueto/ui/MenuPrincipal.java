package co.edu.udec.poo.felipe.cueto.ui;

import co.edu.udec.poo.felipe.cueto.domain.model.EstadoTrabajo;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;
import co.edu.udec.poo.felipe.cueto.domain.model.Trabajo;

public class MenuPrincipal {
    private final Evento evento;
    private final Consola consola;
    private final MenuCongresistas menuCongresistas;
    private final MenuTrabajos menuTrabajos;
    private final MenuComites menuComites;
    private final MenuSesiones menuSesiones;

    public MenuPrincipal(Evento evento, Consola consola) {
        this.evento = evento;
        this.consola = consola;
        this.menuCongresistas = new MenuCongresistas(evento, consola);
        this.menuTrabajos = new MenuTrabajos(evento, consola);
        this.menuComites = new MenuComites(evento, consola);
        this.menuSesiones = new MenuSesiones(evento, consola);
    }

    public void ejecutar() {
        int opcion;
        do {
            consola.mensaje("");
            consola.mensaje("=== " + evento.getNombre().toUpperCase() + " ===");
            consola.mensaje("1. Congresistas");
            consola.mensaje("2. Trabajos");
            consola.mensaje("3. Comites");
            consola.mensaje("4. Salas y sesiones");
            consola.mensaje("5. Informacion del evento");
            consola.mensaje("0. Salir");
            opcion = consola.leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> menuCongresistas.ejecutar();
                case 2 -> menuTrabajos.ejecutar();
                case 3 -> menuComites.ejecutar();
                case 4 -> menuSesiones.ejecutar();
                case 5 -> mostrarInformacion();
                case 0 -> consola.mensaje("Hasta luego.");
                default -> consola.mensaje("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void mostrarInformacion() {
        int seleccionados = 0;
        int rechazados = 0;
        for (Trabajo trabajo : evento.getTrabajos()) {
            if (trabajo.getEstado() == EstadoTrabajo.SELECCIONADO) {
                seleccionados++;
            } else if (trabajo.getEstado() == EstadoTrabajo.RECHAZADO) {
                rechazados++;
            }
        }
        consola.mensaje("");
        consola.mensaje("Evento: " + evento);
        consola.mensaje("Congresistas registrados: " + evento.getCongresistas().size());
        consola.mensaje("Trabajos enviados: " + evento.getTrabajos().size());
        consola.mensaje("Trabajos seleccionados: " + seleccionados);
        consola.mensaje("Trabajos rechazados: " + rechazados);
        consola.mensaje("Salas: " + evento.getSalas().size());
        consola.mensaje("Sesiones: " + evento.getSesiones().size());
        consola.mensaje("Miembros del comite de seleccion: " + evento.getComiteSeleccion().getMiembros().size());
        consola.mensaje("Miembros del comite organizador: " + evento.getComiteOrganizador().getMiembros().size());
    }
}