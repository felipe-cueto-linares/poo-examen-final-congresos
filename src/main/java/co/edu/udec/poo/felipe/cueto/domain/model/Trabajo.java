package co.edu.udec.poo.felipe.cueto.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Trabajo {
    private String titulo;
    private String resumen;
    private EstadoTrabajo estado;
    private List<Congresista> autores;

    public Trabajo(String titulo, String resumen, List<Congresista> autores) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo es obligatorio");
        }
        if (resumen == null || resumen.isBlank()) {
            throw new IllegalArgumentException("El resumen es obligatorio");
        }
        if (autores == null || autores.isEmpty()) {
            throw new IllegalArgumentException("El trabajo debe tener al menos un autor");
        }
        this.titulo = titulo;
        this.resumen = resumen;
        this.autores = new ArrayList<>(autores);
        this.estado = EstadoTrabajo.ENVIADO;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getResumen() {
        return resumen;
    }

    public EstadoTrabajo getEstado() {
        return estado;
    }

    public List<Congresista> getAutores() {
        return Collections.unmodifiableList(autores);
    }

    public boolean esAutor(Congresista congresista) {
        return autores.contains(congresista);
    }

    public boolean contienePalabra(String palabra) {
        if (palabra == null || palabra.isBlank()) {
            return false;
        }
        String buscada = palabra.toLowerCase();
        return titulo.toLowerCase().contains(buscada) || resumen.toLowerCase().contains(buscada);
    }

    public int cantidadPalabrasResumen() {
        return resumen.trim().split("\\s+").length;
    }

    public void seleccionar() {
        if (estado != EstadoTrabajo.ENVIADO) {
            throw new IllegalStateException("El trabajo ya fue evaluado por el comite");
        }
        estado = EstadoTrabajo.SELECCIONADO;
    }

    public void rechazar() {
        if (estado != EstadoTrabajo.ENVIADO) {
            throw new IllegalStateException("El trabajo ya fue evaluado por el comite");
        }
        estado = EstadoTrabajo.RECHAZADO;
    }

    @Override
    public String toString() {
        return titulo + " [" + estado + "]";
    }
}