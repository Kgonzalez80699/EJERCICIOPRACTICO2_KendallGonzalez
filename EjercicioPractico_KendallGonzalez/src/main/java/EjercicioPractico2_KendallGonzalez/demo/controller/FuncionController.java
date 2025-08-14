package EjercicioPractico2_KendallGonzalez.demo.controller;
import EjercicioPractico2_KendallGonzalez.demo.domain.Funcion;
import EjercicioPractico2_KendallGonzalez.demo.service.FuncionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Funcion")
public class FuncionController {
    @Autowired
    private FuncionService funcionService;
    
    @GetMapping("/listado")
    public String listadoFunciones(Model model) {
        model.addAttribute("funciones", funcionService.getFunciones());
        return "funciones/listado";
    }

    
    @GetMapping("/nuevo")
    public String nuevaFuncion(Funcion funcion) {
        return "funciones/modificar";
    }

    
    @PostMapping("/guardar")
    public String guardarFuncion(Funcion funcion) {
        funcionService.save(funcion);
        return "redirect:/funciones/listado";
    }

    
    @GetMapping("/editar/{id}")
    public String editarFuncion(@PathVariable("id") Long idFuncion, Model model) {
        Funcion funcion = funcionService.getFunciones(idFuncion);
        model.addAttribute("funcion", funcion);
        return "funciones/modificar";
    }

    
    @GetMapping("/eliminar/{id}")
    public String eliminarFuncion(@PathVariable("id") Long idFuncion) {
        funcionService.delete(idFuncion);
        return "redirect:/funciones/listado";
    }
}
