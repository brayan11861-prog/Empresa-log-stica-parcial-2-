package com.empresa.vista;

import java.util.Scanner;

import com.empresa.logistica.*;
public class main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Conductor conductor = new Conductor(1, "Carlos Ruiz", "B12345");
		String archivo = "vehiculos.dat";

		Object obj = SerializacionUtil.leer(archivo);
		if (obj != null)
			RepositorioVehiculo.setVehiculos((Vehiculo[]) obj);

		int opcion;
		do {
			System.out.println("\n===== MENÚ EMPRESA LOGÍSTICA =====");
			System.out.println("1. Crear Bus");
			System.out.println("2. Crear Camión");
			System.out.println("3. Listar Vehículos");
			System.out.println("4. Buscar Vehículo");
			System.out.println("5. Modificar Vehículo");
			System.out.println("6. Eliminar Vehículo");
			System.out.println("7. Guardar en archivo");
			System.out.println("8. Leer archivo");
			System.out.println("9. Salir");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
			case 1 -> {
				System.out.print("Placa: ");
				String placa = sc.nextLine();
				System.out.print("Marca: ");
				String marca = sc.nextLine();
				System.out.print("Modelo: ");
				String modelo = sc.nextLine();
				System.out.print("Capacidad de carga (kg): ");
				double capacidad = sc.nextDouble();
				System.out.print("Número de pasajeros: ");
				int pasajeros = sc.nextInt();
				sc.nextLine();

				RepositorioVehiculo.agregarVehiculo(new Bus(placa, marca, modelo, capacidad, pasajeros, conductor));
			}

			case 2 -> {
				System.out.print("Placa: ");
				String placa = sc.nextLine();
				System.out.print("Marca: ");
				String marca = sc.nextLine();
				System.out.print("Modelo: ");
				String modelo = sc.nextLine();
				System.out.print("Capacidad de carga (kg): ");
				double capacidad = sc.nextDouble();
				sc.nextLine();
				System.out.print("Tipo de mercancía: ");
				String tipo = sc.nextLine();

				RepositorioVehiculo.agregarVehiculo(new Camion(placa, marca, modelo, capacidad, tipo, conductor));
			}

			case 3 -> RepositorioVehiculo.listarVehiculos();

			case 4 -> {
				System.out.print("Ingrese placa: ");
				String placa = sc.nextLine();
				Vehiculo v = RepositorioVehiculo.buscarPorPlaca(placa);
				System.out.println(v != null ? v : "No encontrado.");
			}

			case 5 -> {
				System.out.print("Ingrese placa del vehículo a modificar: ");
				String placa = sc.nextLine();
				Vehiculo existente = RepositorioVehiculo.buscarPorPlaca(placa);

				if (existente == null) {
					System.out.println("No se encontró un vehículo con esa placa.");
				} else {
					
					boolean esBus = existente instanceof Bus;
					boolean esCamion = existente instanceof Camion;

					System.out.println("Vehículo encontrado: " + existente.getClass().getSimpleName());

					System.out.print("¿Desea modificar este vehículo? (si/no): ");
					String confirmar = sc.nextLine();

					if (!confirmar.equalsIgnoreCase("si")) {
						System.out.println("Modificación cancelada.");
						break;
					}

					System.out.print("Nueva marca: ");
					String marca = sc.nextLine();
					System.out.print("Nuevo modelo: ");
					String modelo = sc.nextLine();
					System.out.print("Nueva capacidad de carga (kg): ");
					double capacidad = sc.nextDouble();
					sc.nextLine();

					Vehiculo modificado = null;

					if (esBus) {
						System.out.print("Nuevo número de pasajeros: ");
						int pasajeros = sc.nextInt();
						sc.nextLine();
						modificado = new Bus(placa, marca, modelo, capacidad, pasajeros, conductor);
					} else if (esCamion) {
						System.out.print("Nuevo tipo de mercancía: ");
						String tipoMercancia = sc.nextLine();
						modificado = new Camion(placa, marca, modelo, capacidad, tipoMercancia, conductor);
					}

					if (modificado != null) {
						RepositorioVehiculo.modificarVehiculo(placa, modificado);
						System.out.println("Vehículo modificado con éxito.");
					} else {
						System.out.println("Error: tipo de vehículo no reconocido.");
					}
				}
			}

			case 6 -> {
				System.out.print("Ingrese placa a eliminar: ");
				RepositorioVehiculo.eliminarVehiculo(sc.nextLine());
			}

			case 7 -> {
				SerializacionUtil.guardar(RepositorioVehiculo.getVehiculos(), archivo);
				System.out.println("Datos guardados correctamente.");
			}

			case 8 -> {
				java.io.File f = new java.io.File(archivo);
				if (!f.exists()) {
					System.out.println("No existe archivo '" + archivo + "'. Use la opción 7 para guardar primero.");
					break;
				}

				Object data = SerializacionUtil.leer(archivo);
				if (data != null) {
					
					RepositorioVehiculo.setVehiculos((Vehiculo[]) data);
					System.out.println("Datos cargados desde '" + archivo + "'.");
					RepositorioVehiculo.listarVehiculos();
				} else {
					System.out.println("Error al leer el archivo o el archivo está vacío.");
				}
			}

			case 9 -> System.out.println("Saliendo");
			default -> System.out.println("Opción inválida.");
			}
		} while (opcion != 9);

		sc.close();
	}
}
