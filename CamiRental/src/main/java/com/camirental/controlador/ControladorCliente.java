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

@WebServlet(name = "ControladorCliente", urlPatterns = {"/ControladorCliente"}) 
public class ControladorCliente extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession sesion = request.getSession();
        Usuario cli = (Usuario) sesion.getAttribute("usuarioLogueado");
        
        if (cli == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        
        ServicioDAO dao = new ServicioDAO();
        
        List<Servicio> viajesDelCliente = dao.listarServiciosPorCliente(cli.getIdUsuario());
        
        request.setAttribute("misViajes", viajesDelCliente);
        request.getRequestDispatcher("dashboardCliente.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if ("reservar".equals(accion)) {
            Servicio s = new Servicio();
            ServicioDAO dao = new ServicioDAO();
            
            HttpSession sesion = request.getSession();
            Usuario cli = (Usuario) sesion.getAttribute("usuarioLogueado");
            
            String origen = request.getParameter("origen");
            String destino = request.getParameter("destino");
            
            if (cli != null) {
                s.setIdCliente(cli.getIdUsuario());
            } else {
                s.setIdCliente(0);
            }
            
            s.setIdVehiculo(1); 
            s.setOrigen(origen);
            s.setDestino(destino);
            s.setEstado("CREADO"); 
            
            java.text.SimpleDateFormat format = new java.text.SimpleDateFormat("yyyy-MM-dd");
            try {
                s.setFechaInicio(format.parse(request.getParameter("fechaInicio")));
            } catch (Exception e) { 
                s.setFechaInicio(new java.util.Date()); 
            }
            
            double precioBase = 0.0;
            
            if ("Arequipa".equals(origen) && "Caylloma".equals(destino)) {
                precioBase = 150.00; 
            } else if ("Caylloma".equals(origen) && "Arequipa".equals(destino)) {
                precioBase = 120.00; 
            } else {
                precioBase = 200.00; 
            }
            
            s.calcularFacturacion(precioBase);
            dao.registrarServicio(s);
            
            response.sendRedirect("ControladorCliente");
        }
    }
}