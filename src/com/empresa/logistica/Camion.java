package com.empresa.logistica;

public class Camion extends Vehiculo {
    private String tipoMercancia;

    public Camion(String placa, String marca, String modelo, double capacidadCarga, String tipoMercancia, Conductor conductor) {
        super(placa, marca, modelo, capacidadCarga, conductor);
        this.tipoMercancia = tipoMercancia;
    }

    public void setTipoMercancia(String tipoMercancia) {
        this.tipoMercancia = tipoMercancia;
    }

    @Override
    public String toString() {
        return "Camión [" + super.toString() + ", Tipo de mercancía: " + tipoMercancia + "]";
    }
}
