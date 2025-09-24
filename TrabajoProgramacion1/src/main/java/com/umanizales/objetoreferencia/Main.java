package com.umanizales.objetoreferencia;

import com.umanizales.objetoreferencia.model.Vehiculo;

public class Main {
    public static void main(String[] args) {
        // Ejemplo de creación de un vehículo
        Vehiculo miVehiculo = new Vehiculo("Automóvil", "Toyota Corolla", "ABC123", 1800, "Rojo");
        
        // Mostrar información del vehículo
        System.out.println("Información del vehículo:");
        System.out.println("Tipo: " + miVehiculo.getTypeVehicle());
        System.out.println("Vehículo: " + miVehiculo.getVehicle());
        System.out.println("Placa: " + miVehiculo.getPlate());
        System.out.println("Cilindraje: " + miVehiculo.getCilindraje() + " cc");
        System.out.println("Color: " + miVehiculo.getColor());
    }
}
