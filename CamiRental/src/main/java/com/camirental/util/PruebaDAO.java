package com.camirental.util;

import com.camirental.dao.ServicioDAO;
import com.camirental.modelo.Servicio;
import java.util.Date;
import java.util.List;

public class PruebaDAO {
    
    public static void main(String[] args) {
        
        ServicioDAO dao = new ServicioDAO();
        
        System.out.println("--- INICIANDO PRUEBA DE ESCRITURA (INSERT) ---");
        
        Servicio nuevoViaje = new Servicio();
        
        nuevoViaje.setIdCliente(1); 
        nuevoViaje.setIdVehiculo(1); 
        
        nuevoViaje.setOrigen("Arequipa");
        nuevoViaje.setDestino("Caylloma");
        nuevoViaje.setFechaInicio(new Date());
        nuevoViaje.setEstado("CREADO");
        
        nuevoViaje.calcularFacturacion(150.00);
        
        boolean exito = dao.registrarServicio(nuevoViaje);
        
        if (exito) {
            System.out.println("✅ ¡Éxito! El viaje a Caylloma se guardó en la base de datos.");
        } else {
            System.out.println("❌ Falló el registro. Revisa si tienes un cliente ID 1 y vehículo ID 1.");
        }
        
        System.out.println("\n--- INICIANDO PRUEBA DE LECTURA (SELECT) ---");
        
        List<Servicio> lista = dao.listarServicios();
        
        for (Servicio s : lista) {
            System.out.println("ID: " + s.getIdServicio() + 
                               " | Ruta: " + s.getOrigen() + " -> " + s.getDestino() + 
                               " | Subtotal: $" + s.getPrecioSubtotalUsd() +
                               " | IGV: $" + s.getIgvUsd() +
                               " | Total: $" + s.getPrecioTotalUsd() + 
                               " | Estado: " + s.getEstado());
        }
    }
}