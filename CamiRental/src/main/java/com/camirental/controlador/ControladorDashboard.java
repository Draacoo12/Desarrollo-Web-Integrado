package com.camirental.controlador;

import com.camirental.dao.ServicioDAO;
import com.camirental.modelo.Servicio;
import com.camirental.modelo.Usuario;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ControladorDashboard", urlPatterns = {"/ControladorDashboard"})
public class ControladorDashboard extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        ServicioDAO dao = new ServicioDAO();
        com.camirental.dao.UsuarioDAO uDao = new com.camirental.dao.UsuarioDAO();
        
        request.setAttribute("viajes", dao.listarServicios());
        
        request.setAttribute("historialGlobal", dao.listarHistorialGlobal());
        
        request.setAttribute("usuariosClientes", uDao.listarUsuariosClientes());
        
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        ServicioDAO dao = new ServicioDAO();

        HttpSession sesion = request.getSession();
        Usuario admin = (Usuario) sesion.getAttribute("usuarioLogueado");
        String nombreAutor = (admin != null) ? admin.getNombreCompleto() : "Sistema";
        String rolAutor = (admin != null) ? admin.getRol() : "ADMIN";

        if ("guardar".equals(accion)) {

            Servicio s = new Servicio();
            s.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
            s.setIdVehiculo(Integer.parseInt(request.getParameter("idVehiculo")));
            s.setOrigen(request.getParameter("origen"));
            s.setDestino(request.getParameter("destino"));
            s.setEstado("CREADO");
            
            java.text.SimpleDateFormat format = new java.text.SimpleDateFormat("yyyy-MM-dd");
            try { s.setFechaInicio(format.parse(request.getParameter("fechaInicio"))); } 
            catch (Exception e) { s.setFechaInicio(new java.util.Date()); }
            
            s.calcularFacturacion(Double.parseDouble(request.getParameter("subtotal")));
            dao.registrarServicio(s);
            dao.registrarAuditoria(0, s.getIdCliente(), nombreAutor, rolAutor, "CREACIÓN", "Se registró una nueva solicitud de transporte hacia " + s.getDestino());
            
            response.sendRedirect("ControladorDashboard");
        }
        
        else if ("actualizar".equals(accion)) {
            Servicio s = new Servicio();
            s.setIdServicio(Integer.parseInt(request.getParameter("idServicio")));
            s.setOrigen(request.getParameter("origen"));
            s.setDestino(request.getParameter("destino"));
            s.setEstado(request.getParameter("estado"));
            
            java.text.SimpleDateFormat format = new java.text.SimpleDateFormat("yyyy-MM-dd");
            try { s.setFechaInicio(format.parse(request.getParameter("fechaInicio"))); } 
            catch (Exception e) { s.setFechaInicio(new java.util.Date()); }
            
            dao.actualizarServicio(s);

            dao.registrarAuditoria(s.getIdServicio(), 0, nombreAutor, rolAutor, "MODIFICACIÓN", "Se cambió estado a: " + s.getEstado());
            
            response.sendRedirect("ControladorDashboard");
        }
        
        else if ("eliminar".equals(accion)) {
            int idServicio = Integer.parseInt(request.getParameter("idServicio"));
            
            dao.registrarAuditoria(idServicio, 0, nombreAutor, rolAutor, "ELIMINACIÓN", "El administrador borró la solicitud permanentemente.");
            
            dao.eliminarServicio(idServicio);
            response.sendRedirect("ControladorDashboard");
        }
    }
}