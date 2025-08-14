package EjercicioPractico2_KendallGonzalez.demo.dao;
import EjercicioPractico2_KendallGonzalez.demo.domain.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReservacionDao extends JpaRepository <Reservacion, Long>{
    
}
