package co.edu.udec.poo.felipe.cueto.ui;

import co.edu.udec.poo.felipe.cueto.domain.model.Congresista;
import co.edu.udec.poo.felipe.cueto.domain.model.Evento;
import co.edu.udec.poo.felipe.cueto.domain.model.Trabajo;

import java.util.ArrayList;
import java.util.List;

public class MenuTrabajos {
    private final Evento evento;
    private final Consola consola;

    public MenuTrabajos(Evento evento, Consola consola) {
        this.evento = evento;
        this.consola = consola;
    }

    public void ejecutar() {
        int opcion;
        do {
            consola.mensaje("");
            consola.mensaje("=== TRABAJOS ===");
            consola.mensaje("1. Enviar trabajo");
            consola.mensaje("2. Listar trabajos enviados");
            consola.mensaje("3. Ver detalle de un trabajo");
            consola.mensaje("4. Listar trabajos de un autor");
            consola.mensaje("5. Buscar trabajos por palabra clave");
            consola.mensaje("6. Listar trabajos seleccionados");
            consola.mensaje("0. Volver");
            opcion = consola.leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> enviar();
                case 2 -> consola.listar("Trabajos enviados (total: " + evento.getTrabajos().size() + ")", evento.getTrabajos());
                case 3 -> verDetalle();
                case 4 -> listarPorAutor();
                case 5 -> buscarPorPalabra();
                case 6 -> consola.listar("Trabajos seleccionados", evento.trabajosSeleccionados());
                case 0 -> {
                }
                default -> consola.mensaje("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void enviar() {
        String titulo = consola.leerTexto("Titulo: ");
        String resumen = consola.leerTexto("Resumen: ");
        List<Congresista> autores = new ArrayList<>();
        while (true) {
            List<Congresista> disponibles = new ArrayList<>(evento.getCongresistas());
            disponibles.removeAll(autores);
            Congresista autor = consola.elegir("Seleccione un autor (0 para terminar)", disponibles);
            if (autor == null) {
                break;
            }
            autores.add(autor);
            consola.mensaje("Autor agregado: " + autor.getNombreCompleto());
        }
        try {
            Trabajo trabajo = new Trabajo(titulo, resumen, autores);
            evento.enviarTrabajo(trabajo);
            consola.mensaje("Trabajo enviado: " + trabajo);
        } catch (IllegalArgumentException | IllegalStateException e) {
            consola.mensaje("No se pudo enviar el trabajo: " + e.getMessage());
        }
    }

    private void verDetalle() {
        Trabajo trabajo = consola.elegir("Seleccione un trabajo", evento.getTrabajos());
        if (trabajo == null) {
            return;
        }
        consola.mensaje("Titulo: " + trabajo.getTitulo());
        consola.mensaje("Resumen: " + trabajo.getResumen());
        consola.mensaje("Palabras del resumen: " + trabajo.cantidadPalabrasResumen());
        consola.mensaje("Estado: " + trabajo.getEstado());
        consola.listar("Autores", trabajo.getAutores());
    }

    private void listarPorAutor() {
        Congresista autor = consola.elegir("Seleccione un autor", evento.getCongresistas());
        if (autor == null) {
            return;
        }
        consola.listar("Trabajos de " + autor.getNombreCompleto(), evento.trabajosDeAutor(autor));
    }

    private void buscarPorPalabra() {
        String palabra = consola.leerTexto("Palabra clave: ");
        List<Trabajo> resultado = new ArrayList<>();
        for (Trabajo trabajo : evento.getTrabajos()) {
            if (trabajo.contienePalabra(palabra)) {
                resultado.add(trabajo);
            }
        }
        consola.listar("Trabajos que contienen \"" + palabra + "\"", resultado);
    }
}