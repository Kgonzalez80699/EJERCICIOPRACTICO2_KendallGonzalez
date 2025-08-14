package EjercicioPractico2_KendallGonzalez.demo.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import EjercicioPractico2_KendallGonzalez.demo.domain.Funcion;
        
public interface FuncionDao extends JpaRepository<Funcion, Long>{
    
}
