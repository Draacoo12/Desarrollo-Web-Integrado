package com.camirental.dao;

import com.camirental.util.ConexionDB;
import com.camirental.modelo.Servicio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAO {
    
    public boolean registrarServicio(Servicio servicio) {
        String sql = "INSERT INTO servicio (id_cliente, id_vehiculo, origen, destino, fecha_inicio, fecha_fin, "
                   + "precio_subtotal_usd, igv_usd, precio_total_usd, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, servicio.getIdCliente());
            ps.setInt(2, servicio.getIdVehiculo());
            ps.setString(3, servicio.getOrigen());
            ps.setString(4, servicio.getDestino());
            
            ps.setDate(5, new java.sql.Date(servicio.getFechaInicio().getTime()));
            
            if (servicio.getFechaFin() != null) {
                ps.setDate(6, new java.sql.Date(servicio.getFechaFin().getTime()));
            } else {
                ps.setNull(6, java.sql.Types.DATE);
            }
            
            ps.setDouble(7, servicio.getPrecioSubtotalUsd());
            ps.setDouble(8, servicio.getIgvUsd());
            ps.setDouble(9, servicio.getPrecioTotalUsd());
            ps.setString(10, servicio.getEstado());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al registrar servicio en Flor del Mundo: " + e.getMessage());
            return false;
        }
    }
    
    public List<Servicio> listarServicios() {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicio ORDER BY id_servicio DESC"; 
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Servicio s = new Servicio();
                s.setIdServicio(rs.getInt("id_servicio"));
                s.setIdCliente(rs.getInt("id_cliente"));
                s.setIdVehiculo(rs.getInt("id_vehiculo"));
                s.setOrigen(rs.getString("origen"));
                s.setDestino(rs.getString("destino"));
                s.setFechaInicio(rs.getDate("fecha_inicio"));
                s.setFechaFin(rs.getDate("fecha_fin"));
                s.setPrecioSubtotalUsd(rs.getDouble("precio_subtotal_usd"));
                s.setIgvUsd(rs.getDouble("igv_usd"));
                s.setPrecioTotalUsd(rs.getDouble("precio_total_usd"));
                s.setEstado(rs.getString("estado"));
                
                lista.add(s);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar los servicios de Flor del Mundo: " + e.getMessage());
        }
        
        return lista;
    }

    public List<Servicio> listarServiciosPorCliente(int idCliente) {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicio WHERE id_cliente = ? ORDER BY id_servicio DESC";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Servicio s = new Servicio();
                s.setIdServicio(rs.getInt("id_servicio"));
                s.setIdCliente(rs.getInt("id_cliente"));
                s.setIdVehiculo(rs.getInt("id_vehiculo"));
                s.setOrigen(rs.getString("origen"));
                s.setDestino(rs.getString("destino"));
                s.setFechaInicio(rs.getDate("fecha_inicio"));
                s.setFechaFin(rs.getDate("fecha_fin"));
                s.setPrecioSubtotalUsd(rs.getDouble("precio_subtotal_usd"));
                s.setIgvUsd(rs.getDouble("igv_usd"));
                s.setPrecioTotalUsd(rs.getDouble("precio_total_usd"));
                s.setEstado(rs.getString("estado"));
                
                lista.add(s);
            }
        } catch (SQLException e) { 
            System.err.println("Error al listar los servicios por cliente: " + e.getMessage());
        }
        return lista;
    }
    public boolean actualizarServicio(Servicio s) {
        String sql = "UPDATE servicio SET origen = ?, destino = ?, fecha_inicio = ?, estado = ? WHERE id_servicio = ?";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, s.getOrigen());
            ps.setString(2, s.getDestino());
            ps.setDate(3, new java.sql.Date(s.getFechaInicio().getTime()));
            ps.setString(4, s.getEstado());
            ps.setInt(5, s.getIdServicio());
            
            int filas = ps.executeUpdate();
            return filas > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar el servicio desde el panel Admin: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarServicio(int idServicio) {
        String sql = "DELETE FROM servicio WHERE id_servicio = ?";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idServicio);
            int filas = ps.executeUpdate();
            return filas > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar el servicio: " + e.getMessage());
            return false;
        }
    }

    public void registrarAuditoria(int idServicio, int idCliente, String autor, String rol, String accion, String detalle) {
        String sql = "INSERT INTO historial_cambios (id_servicio, id_cliente, autor_cambio, rol_autor, tipo_accion, detalle_cambio) VALUES (?, ?, ?, ?, ?, ?)";
        try (java.sql.Connection con = com.camirental.util.ConexionDB.obtenerConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idServicio);
            ps.setInt(2, idCliente);
            ps.setString(3, autor);
            ps.setString(4, rol);
            ps.setString(5, accion);
            ps.setString(6, detalle);
            ps.executeUpdate();
            
        } catch (java.sql.SQLException e) {
            System.err.println("Error al registrar auditoría: " + e.getMessage());
        }
    }

    public java.util.List<com.camirental.modelo.Historial> listarHistorialGlobal() {
        java.util.List<com.camirental.modelo.Historial> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM historial_cambios ORDER BY fecha_registro DESC";
        
        try (java.sql.Connection con = com.camirental.util.ConexionDB.obtenerConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                com.camirental.modelo.Historial h = new com.camirental.modelo.Historial();
                h.setIdHistorial(rs.getInt("id_historial"));
                h.setIdServicio(rs.getInt("id_servicio"));
                h.setIdCliente(rs.getInt("id_cliente"));
                h.setAutorCambio(rs.getString("autor_cambio"));
                h.setRolAutor(rs.getString("rol_autor"));
                h.setTipoAccion(rs.getString("tipo_accion"));
                h.setDetalleCambio(rs.getString("detalle_cambio"));
                h.setFechaRegistro(rs.getTimestamp("fecha_registro"));
                lista.add(h);
            }
        } catch (java.sql.SQLException e) {
            System.err.println("Error al listar historial: " + e.getMessage());
        }
        return lista;
    }
}