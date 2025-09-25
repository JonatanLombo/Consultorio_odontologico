
package persistencia;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import logica.Odontologo;
import logica.Usuario;
import persistencia.exceptions.NonexistentEntityException;

public class ControladoraPersistencia {
    
    HorarioJpaController horarioJpa = new HorarioJpaController();
    OdontologoJpaController odontoJpa = new OdontologoJpaController();
    PacienteJpaController pacienteJpa = new PacienteJpaController();
    ResponsableJpaController responsJpa = new ResponsableJpaController();
    SecretarioJpaController secretarioJpa = new SecretarioJpaController();
    TurnoJpaController turnoJpa = new TurnoJpaController();
    UsuarioJpaController usuaJpa = new UsuarioJpaController();
    PersonaJpaController persoJpa = new PersonaJpaController();

    public void crearUsuario(Usuario usua) {
        //Recible los datos de logica y los crea en la BD
        usuaJpa.create(usua);
    }

    public List<Usuario> getUsuarios() {
        return usuaJpa.findUsuarioEntities();
    }

    public void borrarUsuario(int id) {
        try {
            usuaJpa.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Usuario traerUsuario(int id) {
        return usuaJpa.findUsuario(id);
    }

    public void editarUsuario(Usuario usua) {
        try {
            usuaJpa.edit(usua);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Odontologo> getOdontologos() {
        return odontoJpa.findOdontologoEntities();
    }

    
    
    
}
