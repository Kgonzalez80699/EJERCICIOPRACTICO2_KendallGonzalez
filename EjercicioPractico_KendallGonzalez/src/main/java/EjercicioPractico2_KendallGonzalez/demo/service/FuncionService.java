package EjercicioPractico2_KendallGonzalez.demo.service;

import EjercicioPractico2_KendallGonzalez.demo.domain.Funcion;
import java.util.List;


public interface FuncionService {
    public List<Funcion> getFunciones(boolean activo);
    
    public Funcion getFunciones(Funcion funcion);
    
    public void save(Funcion funcion);
    
    public void delete(Funcion funcion);

    public Object getFunciones();

    public Funcion getFunciones(Long idFuncion);

    public void delete(Long idFuncion);
}
