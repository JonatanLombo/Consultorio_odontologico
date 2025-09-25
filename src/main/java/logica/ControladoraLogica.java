
package logica;

import java.util.List;
import persistencia.ControladoraPersistencia;

public class ControladoraLogica {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public void crearUsuario(String nombreUsuario, String contrasenia, String rol){
        //Recibe los datos del Servlet y los asigna las variables 
        Usuario usua = new Usuario();
        usua.setNombreUsuario(nombreUsuario);
        usua.setContrasenia(contrasenia);
        usua.setRol(rol);
        
        controlPersis.crearUsuario(usua);
    }

    public List<Usuario> getUsuarios() {
       return controlPersis.getUsuarios();
    }

    public void borrarUsuario(int id) {
        controlPersis.borrarUsuario(id);
    }

    public Usuario traerUsuario(int id) {
        return controlPersis.traerUsuario(id);
    }

    public void editarUsuario(Usuario usua) {
        controlPersis.editarUsuario(usua);
    }

    public List<Odontologo> getOdontologos() {
        return controlPersis.getOdontologos();
    }

    public void crearOdonto(String documento, String nombre, String apellido, String telefono, String direccion, String fechaNac, String especialidad) {
        Odontologo odonto = new Odontologo();
        odonto.setDocumento(documento);
        odonto.setNombre(nombre);
        odonto.setApellido(apellido);
        odonto.setTelefono(telefono);
        odonto.setDireccion(direccion);
        odonto.setFecha_nac(fechaNac);
        odonto.getEspecialidad();
    }

}