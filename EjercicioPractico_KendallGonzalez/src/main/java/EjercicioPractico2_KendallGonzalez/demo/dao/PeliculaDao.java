package EjercicioPractico2_KendallGonzalez.demo.dao;
import EjercicioPractico2_KendallGonzalez.demo.domain.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PeliculaDao extends JpaRepository <Pelicula, Long>{
    
}
