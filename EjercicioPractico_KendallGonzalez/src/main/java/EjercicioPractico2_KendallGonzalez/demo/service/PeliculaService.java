/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPractico2_KendallGonzalez.demo.service;
import EjercicioPractico2_KendallGonzalez.demo.domain.Pelicula;

/**
 *
 * @author HP
 */
public interface PeliculaService {
    public Pelicula getPeliculas(Pelicula pelicula);
    
    public void save(Pelicula pelicula);
    
    public void delete(Pelicula pelicula);

    public void delete(Long idPelicula);

    public Pelicula getPelicula(Long idPelicula);

    //public void save(Pelicula pelicula);
    
    public Object getPeliculas();
}
