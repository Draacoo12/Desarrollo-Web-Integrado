package com.camirental.modelo;

public class Vehiculo {
    
    private int idVehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private String estado;
    private boolean internetSatelital;
    private int kilometraje;
    private String ubicacion_actual;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, String placa, String marca, String modelo, String estado, boolean internetSatelital, int kilometraje, String ubicacion_actual) {
        this.idVehiculo = idVehiculo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.internetSatelital = internetSatelital;
        this.kilometraje = kilometraje;
        this.ubicacion_actual = ubicacion_actual;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isInternetSatelital() {
        return internetSatelital;
    }

    public void setInternetSatelital(boolean internetSatelital) {
        this.internetSatelital = internetSatelital;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getUbicacion_actual() {
        return ubicacion_actual;
    }

    public void setUbicacion_actual(String ubicacion_actual) {
        this.ubicacion_actual = ubicacion_actual;
    }
}