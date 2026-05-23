package com.camirental.controlador;

import com.camirental.dao.UsuarioDAO;
import com.camirental.modelo.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ControladorUsuario", urlPatterns = {"/ControladorUsuario"})
public class ControladorUsuario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        UsuarioDAO dao = new UsuarioDAO();
        
        if ("crearCliente".equals(accion)) {
            Usuario usu = new Usuario();
            usu.setNombreCompleto(request.getParameter("nombreCompleto"));
            usu.setCorreo(request.getParameter("correo"));
            usu.setClave(request.getParameter("clave"));
            usu.setRol(request.getParameter("rol"));
            
            boolean exito = dao.registrarUsuario(usu);
            
            if (exito) {
                javax.servlet.http.HttpSession sesion = request.getSession();
                Usuario admin = (Usuario) sesion.getAttribute("usuarioLogueado");
                String nombreAutor = (admin != null) ? admin.getNombreCompleto() : "Sistema";
                String rolAutor = (admin != null) ? admin.getRol() : "ADMIN";
                String nombreEmpresa = request.getParameter("nombreCompleto");

                com.camirental.dao.ServicioDAO auditoria = new com.camirental.dao.ServicioDAO();
                auditoria.registrarAuditoria(0, 0, nombreAutor, rolAutor, "NUEVA CUENTA", "Se generó acceso corporativo para: " + nombreEmpresa);
                
                response.sendRedirect("ControladorDashboard?mensaje=UsuarioCreado");
            } else {
                response.sendRedirect("ControladorDashboard?error=FalloRegistro");
            }
        }
        
        else if ("eliminarUsuario".equals(accion)) {
            int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
            String nombreEmpresa = request.getParameter("nombreEmpresa");
            
            javax.servlet.http.HttpSession sesion = request.getSession();
            Usuario admin = (Usuario) sesion.getAttribute("usuarioLogueado");
            String nombreAutor = (admin != null) ? admin.getNombreCompleto() : "Sistema";
            String rolAutor = (admin != null) ? admin.getRol() : "ADMIN";
            
            boolean exito = dao.eliminarUsuario(idUsuario);
            
            if (exito) {
                com.camirental.dao.ServicioDAO auditoria = new com.camirental.dao.ServicioDAO();
                auditoria.registrarAuditoria(0, 0, nombreAutor, rolAutor, "ELIMINAR USUARIO", "Se revocó el acceso permanentemente a: " + nombreEmpresa);
                
                response.sendRedirect("ControladorDashboard?mensaje=UsuarioEliminado");
            } else {
                response.sendRedirect("ControladorDashboard?error=ErrorEliminarUsuario");
            }
        }
    }
}