package com.empresa.logistica;

import java.io.Serializable;

public class RepositorioVehiculo implements Serializable {
    private static final int MAX_VEHICULOS = 50;
    private static Vehiculo[] vehiculos = new Vehiculo[MAX_VEHICULOS];
    private static int contador = 0;

    
    public static Vehiculo[] getVehiculos() {
        return vehiculos;
    }

    public static void setVehiculos(Vehiculo[] nuevosVehiculos) {
        vehiculos = nuevosVehiculos;
        contador = 0;
        for (Vehiculo v : vehiculos) {
            if (v != null) contador++;
        }
    }

    

   
    public static void agregarVehiculo(Vehiculo v) {
        if (contador < MAX_VEHICULOS) {
            vehiculos[contador++] = v;
            System.out.println("Vehículo agregado correctamente.");
        } else {
            System.out.println("No se pueden agregar más vehículos.");
        }
    }

    public static void listarVehiculos() {
        if (contador == 0) {
            System.out.println("No hay vehículos registrados.");
            return;
        }
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + vehiculos[i]);
        }
    }

    public static Vehiculo buscarPorPlaca(String placa) {
        for (int i = 0; i < contador; i++) {
            if (vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                return vehiculos[i];
            }
        }
        return null;
    }

    public static void eliminarVehiculo(String placa) {
        for (int i = 0; i < contador; i++) {
            if (vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                vehiculos[i] = vehiculos[contador - 1];
                vehiculos[contador - 1] = null;
                contador--;
                System.out.println("Vehículo eliminado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró el vehículo con esa placa.");
    }

    public static void modificarVehiculo(String placa, Vehiculo nuevoVehiculo) {
        for (int i = 0; i < contador; i++) {
            if (vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                vehiculos[i] = nuevoVehiculo;
                System.out.println("Vehículo modificado correctamente.");
                return;
            }
        }
        System.out.println("Vehículo no encontrado.");
    }
}
