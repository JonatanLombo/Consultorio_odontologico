
package Servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.ControladoraLogica;
import logica.Usuario;


@WebServlet(name = "SvEditarUsuarios", urlPatterns = {"/SvEditarUsuarios"})
public class SvEditarUsuarios extends HttpServlet {

     ControladoraLogica controlLogica = new ControladoraLogica();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //Obtiene el id a editar
        int id = Integer.parseInt(request.getParameter("id"));
        //Metodo de busqueda id en la BD
        Usuario usua = controlLogica.traerUsuario(id);
        //Sesión para manejar el Id
        HttpSession miSession = request.getSession();
        miSession.setAttribute("usuaEditar", usua);
        //Redirección a la plantilla de editar datos
        response.sendRedirect("editar_usuario.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
         //Traer los datos del form
        String nombre = request.getParameter("nomUsuario");
        String contrasenia = request.getParameter("contrasenia");
        String rol = request.getParameter("rol");
        //Obtiene el objeto completo incluido Id para identificar el dato a modificar
        Usuario usua = (Usuario)request.getSession().getAttribute("usuaEditar");
        //Asigna los nuevos valores
        usua.setNombreUsuario(nombre);
        usua.setContrasenia(contrasenia);
        usua.setRol(rol);
      
        //Pasa los datos a la logica
        controlLogica.editarUsuario(usua);
        //Redirecciona a ver usuarios
        response.sendRedirect("SvUsuarios");
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
