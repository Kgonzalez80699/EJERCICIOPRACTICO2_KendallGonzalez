package EjercicioPractico2_KendallGonzalez.demo.service.impl;
import EjercicioPractico2_KendallGonzalez.demo.dao.PeliculaDao;
import EjercicioPractico2_KendallGonzalez.demo.domain.Pelicula;
import EjercicioPractico2_KendallGonzalez.demo.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PeliculaServiceImpl implements PeliculaService{
    @Autowired
    private PeliculaDao peliculaDao;

    @Override
    @Transactional
    public List<Pelicula> getPeliculas() {
        return peliculaDao.findAll();
    }

    @Override
    @Transactional
    public Pelicula getPelicula(Long idPelicula) {
        return peliculaDao.findById(idPelicula).orElse(null);
    }

    @Override
    @Transactional
    public void save(Pelicula pelicula) {
        peliculaDao.save(pelicula);
    }

    @Override
    @Transactional
    public void delete(Long idPelicula) {
        peliculaDao.deleteById(idPelicula);
    }

    @Override
    public Pelicula getPeliculas(Pelicula pelicula) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(Pelicula pelicula) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
