package com.umanizales.objetoreferencia.model;

public class Vehiculo {
    // Atributos privados
    private String typeVehicle;
    private String vehicle;
    private String plate;
    private int cilindraje;
    private String color;

    // Constructor
    public Vehiculo(String typeVehicle, String vehicle, String plate, int cilindraje, String color) {
        this.typeVehicle = typeVehicle;
        this.vehicle = vehicle;
        this.plate = plate;
        this.cilindraje = cilindraje;
        this.color = color;
    }

    // Getters
    public String getTypeVehicle() {
        return typeVehicle;
    }

    public String getVehicle() {
        return vehicle;
    }

    public String getPlate() {
        return plate;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public String getColor() {
        return color;
    }

    // Método para mostrar los atributos
    public void mostrar() {
        System.out.println("Tipo de vehículo: " + typeVehicle);
        System.out.println("Vehículo: " + vehicle);
        System.out.println("Placa: " + plate);
        System.out.println("Cilindraje: " + cilindraje);
        System.out.println("Color: " + color);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        // Crear un arreglo de 3 vehículos diferentes
        Vehiculo[] vehiculos = new Vehiculo[3];
        
        // Crear los objetos Vehiculo
        vehiculos[0] = new Vehiculo("Motocicleta", "Honda CBR 600", "ABC123", 600, "Rojo");
        vehiculos[1] = new Vehiculo("Patineta eléctrica", "Xiaomi Mi", "ELC456", 0, "Negro");
        vehiculos[2] = new Vehiculo("Automóvil", "Toyota Corolla", "XYZ789", 1800, "Blanco");
        
        // Recorrer el arreglo y mostrar los atributos de cada vehículo
        System.out.println("=== Listado de Vehículos ===");
        for (int i = 0; i < vehiculos.length; i++) {
            System.out.println("Vehículo #" + (i + 1) + ":");
            vehiculos[i].mostrar();
        }
    }
}
