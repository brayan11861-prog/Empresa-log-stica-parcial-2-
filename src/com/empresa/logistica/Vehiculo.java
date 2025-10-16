package com.empresa.logistica;
import java.io.Serializable;

public abstract class Vehiculo implements Serializable {
    protected String placa;
    protected String marca;
    protected String modelo;
    protected double capacidadCarga;
    protected Conductor conductor;

    public Vehiculo(String placa, String marca, String modelo, double capacidadCarga, Conductor conductor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadCarga = capacidadCarga;
        this.conductor = conductor;
    }

    public String getPlaca() {
        return placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public Conductor getConductor() {
        return conductor;
    }

    @Override
    public String toString() {
        return "Placa: " + placa + ", Marca: " + marca + ", Modelo: " + modelo +
               ", Capacidad: " + capacidadCarga + " kg, Conductor: " + conductor;
    }
}

