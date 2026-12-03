package co.edu.udec.poo.felipe.cueto.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Comite {
    protected String nombre;
    protected List<Congresista> miembros = new ArrayList<>();

    public Comite(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del comite es obligatorio");
        }
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarMiembro(Congresista congresista) {
        if (congresista == null) {
            throw new IllegalArgumentException("El congresista no puede ser nulo");
        }
        if (!miembros.contains(congresista)) {
            miembros.add(congresista);
        }
    }

    public boolean esMiembro(Congresista congresista) {
        return miembros.contains(congresista);
    }

    public List<Congresista> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }
}