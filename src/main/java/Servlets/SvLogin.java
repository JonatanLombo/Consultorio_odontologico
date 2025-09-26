
package Servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.ControladoraLogica;

@WebServlet(name = "SvLogin", urlPatterns = {"/SvLogin"})
public class SvLogin extends HttpServlet {
    
    ControladoraLogica controlLogica = new ControladoraLogica();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Trae la respuesta del form
        String usuario = request.getParameter("usuario");
        String contrasenia = request.getParameter("contrasenia");
        // Crea un metodo de validación de credenciales
        boolean validacion = false;
        validacion = controlLogica.verificarIngreso(usuario,contrasenia);
        //Asigna la sesión a las credenciales correctas
        if(validacion == true){
            HttpSession miSession = request.getSession(true);
            miSession.setAttribute("usuario", usuario);
            response.sendRedirect("index.jsp");    
        }
        else{
          response.sendRedirect("loginError.jsp");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
