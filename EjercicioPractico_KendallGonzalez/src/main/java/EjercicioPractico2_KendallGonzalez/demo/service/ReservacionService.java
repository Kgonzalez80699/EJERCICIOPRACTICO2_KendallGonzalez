package EjercicioPractico2_KendallGonzalez.demo.service;
import EjercicioPractico2_KendallGonzalez.demo.domain.Reservacion;
//import java.util.Date;
import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import java.util.List;
//import java.util.function.Function;
//import org.springframework.boot.autoconfigure.security.SecurityProperties.User;

@Service
public class ReservacionService {

  /* private final ReservationRepository reservationRepository;
    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }
    @Transactional
    public Reservation createReservation(User user, Function function) {
        Reservacion reservacion = new Reservacion();
        reservation.setUser(user);
        reservation.setFunction(function);
        reservation.setReservationDate(new Date());
        return reservationRepository.save(reservation);
    }
    @Transactional
    public void cancelReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }
    public List<Reservation> getUserReservations(User user) {
        return reservationRepository.findByUser(user);

}*/

    public Object getReservasDelUsuarioActual() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void save(Reservacion reservacion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void delete(Long idReserva) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean reservarFuncion(Long funcionId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
