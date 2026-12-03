package co.edu.udec.poo.felipe.cueto.ui;

import co.edu.udec.poo.felipe.cueto.domain.model.Congresista;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;

import java.time.LocalDate;

public class MenuCongresistas {
    private final Evento evento;
    private final Consola consola;

    public MenuCongresistas(Evento evento, Consola consola) {
        this.evento = evento;
        this.consola = consola;
    }

    public void ejecutar() {
        int opcion;
        do {
            consola.mensaje("");
            consola.mensaje("=== CONGRESISTAS ===");
            consola.mensaje("1. Registrar congresista");
            consola.mensaje("2. Listar congresistas registrados");
            consola.mensaje("3. Listar congresistas con telefono movil");
            consola.mensaje("4. Buscar congresista por correo");
            consola.mensaje("0. Volver");
            opcion = consola.leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> consola.listar("Congresistas registrados", evento.getCongresistas());
                case 3 -> consola.listar("Congresistas con telefono movil", evento.congresistasConTelefono());
                case 4 -> buscarPorCorreo();
                case 0 -> {
                }
                default -> consola.mensaje("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void registrar() {
        String nombre = consola.leerTexto("Nombre: ");
        String apellido = consola.leerTexto("Primer apellido: ");
        String institucion = consola.leerTexto("Institucion afiliada: ");
        String correo = consola.leerTexto("Correo electronico: ");
        String telefono = consola.leerTexto("Telefono movil (Enter para omitir): ");
        try {
            Congresista congresista = new Congresista(nombre, apellido, institucion, correo, telefono, LocalDate.now());
            evento.registrarCongresista(congresista);
            consola.mensaje("Congresista registrado: " + congresista);
        } catch (IllegalArgumentException | IllegalStateException e) {
            consola.mensaje("No se pudo registrar: " + e.getMessage());
        }
    }

    private void buscarPorCorreo() {
        String correo = consola.leerTexto("Correo a buscar: ");
        Congresista congresista = evento.buscarCongresistaPorCorreo(correo);
        if (congresista == null) {
            consola.mensaje("No se encontro un congresista con ese correo.");
        } else {
            consola.mensaje("Encontrado: " + congresista);
        }
    }
}