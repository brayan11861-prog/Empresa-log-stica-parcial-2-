package com.empresa.logistica;
import java.io.Serializable;

public class Conductor implements Serializable {
    private int id;
    private String nombre;
    private String licencia;

    public Conductor(int id, String nombre, String licencia) {
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
    }

    @Override
    public String toString() {
        return nombre + " (Licencia: " + licencia + ")";
    }
}

