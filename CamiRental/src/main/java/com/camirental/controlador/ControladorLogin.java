package com.camirental.controlador;

import com.camirental.dao.UsuarioDAO;
import com.camirental.modelo.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ControladorLogin", urlPatterns = {"/ControladorLogin"})
public class ControladorLogin extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if ("salir".equals(accion)) {
            request.getSession().invalidate();
            // Redirigimos al Login principal
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if ("invitado".equals(accion)) {
            response.sendRedirect("reservaInvitado.jsp");
            return; 
        }

        if ("ingresar".equals(accion)) {
            String correo = request.getParameter("correo");
            String password = request.getParameter("password");

            UsuarioDAO dao = new UsuarioDAO();
            Usuario usuarioAutenticado = dao.validarAcceso(correo, password);
            
            if (usuarioAutenticado != null) {
                HttpSession sesion = request.getSession();
                sesion.setAttribute("usuarioLogueado", usuarioAutenticado);
                
                if ("ADMIN".equals(usuarioAutenticado.getRol())) {
                    response.sendRedirect("ControladorDashboard");
                } else {
                    response.sendRedirect("ControladorCliente");
                }
            } else {
                response.sendRedirect("index.jsp?error=credenciales");
            }
        }
    }
}