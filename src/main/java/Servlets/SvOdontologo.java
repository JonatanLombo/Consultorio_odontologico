
package Servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.ControladoraLogica;
import logica.Odontologo;

@WebServlet(name = "SvOdontologo", urlPatterns = {"/SvOdontologo"})
public class SvOdontologo extends HttpServlet {

    ControladoraLogica controlLogica = new ControladoraLogica();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Odontologo> listaOdonto = new ArrayList<Odontologo>();
        
        listaOdonto = controlLogica.getOdontologos();
        
        HttpSession miSession = request.getSession();
        miSession.setAttribute("listaOdonto", listaOdonto);

        
        response.sendRedirect("ver_odontologos.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         //Traer los datos del form
       /* String documento = request.getParameter("documento");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac = request.getParameter("fechaNac");
        String especialidad = request.getParameter("especialidad");
        //Pasa los datos a la logica
        controlLogica.crearOdonto(documento,nombre,apellido,telefono,direccion,fechaNac,especialidad);
        //Redirecciona a index
        response.sendRedirect("index.jsp");  */
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
