package EjercicioPractico2_KendallGonzalez.demo.controller;

import EjercicioPractico2_KendallGonzalez.demo.domain.Pelicula;
import EjercicioPractico2_KendallGonzalez.demo.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Peliculas")
public class PeliculaController {
    @Autowired
    private PeliculaService peliculaService;
    
    @GetMapping("/listado")
    public String listadoPeliculas(Model model){
        model.addAttribute("funciones", peliculaService.getPeliculas());
        return "pelicula/listado";
    }
    
    @GetMapping("/nuevo")
    public String nuevaPelicula(Pelicula pelicula) {
        return "peliculas/modificar";
    }

    
    @PostMapping("/guardar")
    public String guardarPelicula(Pelicula pelicula) {
        peliculaService.save(pelicula);
        return "redirect:/peliculas/listado";
    }

    // Editar película existente
    @GetMapping("/editar/{id}")
    public String editarPelicula(@PathVariable("id") Long idPelicula, Model model) {
        Pelicula pelicula = peliculaService.getPelicula(idPelicula);
        model.addAttribute("pelicula", pelicula);
        return "peliculas/modificar";
    }
    
    
    @GetMapping("/eliminar/{id}")
    public String eliminarPelicula(@PathVariable("id") Long idPelicula) {
        peliculaService.delete(idPelicula);
        return "redirect:/peliculas/listado";
    }
}
