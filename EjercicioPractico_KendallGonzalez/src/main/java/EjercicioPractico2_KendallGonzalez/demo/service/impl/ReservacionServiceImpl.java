package EjercicioPractico2_KendallGonzalez.demo.service.impl;
import EjercicioPractico2_KendallGonzalez.demo.dao.FuncionDao;
import EjercicioPractico2_KendallGonzalez.demo.dao.ReservacionDao;
import EjercicioPractico2_KendallGonzalez.demo.domain.Funcion;
import EjercicioPractico2_KendallGonzalez.demo.domain.Reservacion;
//import EjercicioPractico2_KendallGonzalez.demo.domain.Usuario;
import EjercicioPractico2_KendallGonzalez.demo.service.ReservacionService;
import EjercicioPractico2_KendallGonzalez.demo.service.UsuarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.stereotype.Service;

@Service
public class ReservacionServiceImpl extends ReservacionService{
    @Autowired
    private ReservacionDao reservaDao;
    
    @Autowired
    private FuncionDao funcionDao;
    
    //@Autowired
    //private UsuarioService userService;

    public List<Reservacion> getReservas() {
        return reservaDao.findAll();
    }

    public Reservacion getReserva(Long idReserva) {
        return reservaDao.findById(idReserva).orElse(null);
    }
    
    public Funcion save(Funcion funcion){
        funcionDao.save(funcion);
        return null;
    }

    @Override
    public void save(Reservacion reservacion) {
        reservaDao.save(reservacion);
    }

    @Override
    public void delete(Long idReserva) {
        reservaDao.deleteById(idReserva);
    }
    
    public boolean reservarFuncion(Long funcionId) {
        // 1. Validar que la función exista
        Funcion funcion = funcionDao.findById(funcionId).orElse(null);
        if (funcion == null) {
            return false;
        }

        // 2. Validar que haya cupos disponibles
        if (funcion.getCuposDisponibles() <= 0) {
            return false;
        }

        // 3. Obtener el usuario autenticado
        //Usuario usuario = userService.getAuthenticatedUser();

        // 4. Crear la nueva reserva
        Reservacion reserva = new Reservacion();
        reserva.setFuncion(funcion);
        //reserva.setUser(user);
        // ... otros campos de la reserva

        try {
            reservaDao.save(reserva);
            funcion.setCuposDisponibles(funcion.getCuposDisponibles() - 1);
            funcionDao.save(funcion);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
