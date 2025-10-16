package com.empresa.logistica;

public class Bus extends Vehiculo {
    private int numPasajeros;

    public Bus(String placa, String marca, String modelo, double capacidadCarga, int numPasajeros, Conductor conductor) {
        super(placa, marca, modelo, capacidadCarga, conductor);
        this.numPasajeros = numPasajeros;
    }

    public void setNumPasajeros(int numPasajeros) {
        this.numPasajeros = numPasajeros;
    }

    @Override
    public String toString() {
        return "Bus [" + super.toString() + ", Pasajeros: " + numPasajeros + "]";
    }
}
