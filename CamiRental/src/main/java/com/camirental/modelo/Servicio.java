package com.camirental.modelo;

import java.util.Date;

public class Servicio {
    
    private int idServicio;
    private int idCliente;
    private int idVehiculo;
    private String origen;
    private String destino;
    private Date fechaInicio;
    private Date fechaFin;
    private double precioSubtotalUsd;
    private double igvUsd;
    private double precioTotalUsd;
    private String estado;

    public Servicio() {
    }

    public Servicio(int idServicio, int idCliente, int idVehiculo, String origen, String destino, Date fechaInicio, Date fechaFin, double precioSubtotalUsd, double igvUsd, double precioTotalUsd, String estado) {
        this.idServicio = idServicio;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.origen = origen;
        this.destino = destino;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioSubtotalUsd = precioSubtotalUsd;
        this.igvUsd = igvUsd;
        this.precioTotalUsd = precioTotalUsd;
        this.estado = estado;
    }

    // CÁLCULO DE IMPUESTOS
    public void calcularFacturacion(double subtotal) {
        this.precioSubtotalUsd = subtotal;
        this.igvUsd = subtotal * 0.18;
        this.precioTotalUsd = this.precioSubtotalUsd + this.igvUsd;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getPrecioSubtotalUsd() {
        return precioSubtotalUsd;
    }

    public void setPrecioSubtotalUsd(double precioSubtotalUsd) {
        this.precioSubtotalUsd = precioSubtotalUsd;
    }

    public double getIgvUsd() {
        return igvUsd;
    }

    public void setIgvUsd(double igvUsd) {
        this.igvUsd = igvUsd;
    }

    public double getPrecioTotalUsd() {
        return precioTotalUsd;
    }

    public void setPrecioTotalUsd(double precioTotalUsd) {
        this.precioTotalUsd = precioTotalUsd;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}