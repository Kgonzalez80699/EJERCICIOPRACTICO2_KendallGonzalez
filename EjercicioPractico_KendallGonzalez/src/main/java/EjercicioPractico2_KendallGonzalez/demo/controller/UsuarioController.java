package EjercicioPractico2_KendallGonzalez.demo.controller;
import EjercicioPractico2_KendallGonzalez.demo.domain.Usuario;
import EjercicioPractico2_KendallGonzalez.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Usuarios")
public class UsuarioController {
    @Autowired
    public UsuarioService usuarioService;
    
    @GetMapping("/listado")
    public String listadoUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.getUsuarios());
        return "usuarios/listado";
    }

    // Formulario nuevo usuario
    @GetMapping("/nuevo")
    public String nuevoUsuario(Usuario usuario) {
        return "usuarios/modificar";
    }

    // Guardar usuario
    @PostMapping("/guardar")
    public String guardarUsuario(Usuario usuario) {
        usuarioService.save(usuario);
        return "redirect:/usuarios/listado";
    }

    // Editar usuario
    @GetMapping("/editar/{id}")
    public String editarUsuario(@PathVariable("id") Long idUsuario, Model model) {
        Usuario usuario = usuarioService.getUsuario(idUsuario);
        model.addAttribute("usuario", usuario);
        return "usuarios/modificar";
    }

    // Eliminar usuario
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable("id") Long idUsuario) {
        usuarioService.delete(idUsuario);
        return "redirect:/usuarios/listado";
    }
}
