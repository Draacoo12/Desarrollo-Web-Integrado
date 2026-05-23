package com.camirental.dao;

import com.camirental.util.ConexionDB;
import com.camirental.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    
    public Usuario validarAcceso(String correo, String clave) {
        Usuario usu = null;
        
        String sql = "SELECT * FROM usuario WHERE correo = ? AND clave = ?";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, correo);
            ps.setString(2, clave);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                usu = new Usuario();
                usu.setIdUsuario(rs.getInt("id_usuario"));
                usu.setNombreCompleto(rs.getString("nombre_completo"));
                usu.setCorreo(rs.getString("correo"));
                usu.setClave(rs.getString("clave"));
                usu.setRol(rs.getString("rol")); 
            }
            
        } catch (SQLException e) {
            System.err.println("Error al validar usuario en el Login: " + e.getMessage());
        }
        
        return usu; 
    }

    public boolean registrarUsuario(Usuario usu) {
        String sql = "INSERT INTO usuario (nombre_completo, correo, clave, rol) VALUES (?, ?, ?, ?)";
        
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, usu.getNombreCompleto());
            ps.setString(2, usu.getCorreo());
            ps.setString(3, usu.getClave());
            ps.setString(4, usu.getRol());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al registrar nueva cuenta corporativa: " + e.getMessage());
            return false;
        }
    }
    public java.util.List<com.camirental.modelo.Usuario> listarUsuariosClientes() {
        java.util.List<com.camirental.modelo.Usuario> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM usuario WHERE rol = 'CLIENTE_FRECUENTE'";
        
        try (java.sql.Connection con = com.camirental.util.ConexionDB.obtenerConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                com.camirental.modelo.Usuario u = new com.camirental.modelo.Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNombreCompleto(rs.getString("nombre_completo"));
                u.setCorreo(rs.getString("correo"));
                u.setRol(rs.getString("rol"));
                lista.add(u);
            }
        } catch (java.sql.SQLException e) {
            System.err.println("Error al listar usuarios clientes: " + e.getMessage());
        }
        return lista;
    }

    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (java.sql.Connection con = com.camirental.util.ConexionDB.obtenerConexion();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
            
        } catch (java.sql.SQLException e) {
            System.err.println("Error al eliminar el usuario en MySQL: " + e.getMessage());
            return false;
        }
    }
}