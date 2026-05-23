package com.camirental.modelo;

public class Cliente {
    private int idCliente;
    private String ruc;
    private String razonSocial;
    private String contactoNombre;
    private String telefono;

    public Cliente() {}

    public Cliente(int idCliente, String ruc, String razonSocial, String contactoNombre, String telefono) {
        this.idCliente = idCliente;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.contactoNombre = contactoNombre;
        this.telefono = telefono;
    }


    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getContactoNombre() {
        return contactoNombre;
    }

    public void setContactoNombre(String contactoNombre) {
        this.contactoNombre = contactoNombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
}