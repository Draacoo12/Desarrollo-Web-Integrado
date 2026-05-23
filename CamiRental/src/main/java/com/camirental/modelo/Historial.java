package com.camirental.modelo;

import java.sql.Timestamp;

public class Historial {
    private int idHistorial;
    private int idServicio;
    private int idCliente;
    private String autorCambio;
    private String rolAutor;
    private String tipoAccion;
    private String detalleCambio;
    private Timestamp fechaRegistro;

    public int getIdHistorial() {
        return idHistorial;
    }

    public void setIdHistorial(int idHistorial) {
        this.idHistorial = idHistorial;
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

    public String getAutorCambio() {
        return autorCambio;
    }

    public void setAutorCambio(String autorCambio) {
        this.autorCambio = autorCambio;
    }

    public String getRolAutor() {
        return rolAutor;
    }

    public void setRolAutor(String rolAutor) {
        this.rolAutor = rolAutor;
    }

    public String getTipoAccion() {
        return tipoAccion;
    }

    public void setTipoAccion(String tipoAccion) {
        this.tipoAccion = tipoAccion;
    }

    public String getDetalleCambio() {
        return detalleCambio;
    }

    public void setDetalleCambio(String detalleCambio) {
        this.detalleCambio = detalleCambio;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }


}