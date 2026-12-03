package co.edu.udec.poo.felipe.cueto;

import co.edu.udec.poo.felipe.cueto.domain.model.ComiteOrganizador;
import co.edu.udec.poo.felipe.cueto.domain.model.ComiteSeleccion;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;
import co.edu.udec.poo.felipe.cueto.ui.Consola;
import co.edu.udec.poo.felipe.cueto.ui.MenuPrincipal;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Consola consola = new Consola();
        Evento evento = crearEvento(consola);
        new MenuPrincipal(evento, consola).ejecutar();
    }

    private static Evento crearEvento(Consola consola) {
        consola.mensaje("=== CONFIGURACION DEL EVENTO ===");
        while (true) {
            String nombre = consola.leerTexto("Nombre del evento: ");
            LocalDate inicio = consola.leerFecha("Fecha de inicio");
            LocalDate fin = consola.leerFecha("Fecha de fin");
            String nombreComiteSeleccion = consola.leerTexto("Nombre del comite de seleccion: ");
            String nombreComiteOrganizador = consola.leerTexto("Nombre del comite organizador: ");
            try {
                return new Evento(nombre, inicio, fin,
                        new ComiteSeleccion(nombreComiteSeleccion),
                        new ComiteOrganizador(nombreComiteOrganizador));
            } catch (IllegalArgumentException e) {
                consola.mensaje("No se pudo crear el evento: " + e.getMessage());
            }
        }
    }
}