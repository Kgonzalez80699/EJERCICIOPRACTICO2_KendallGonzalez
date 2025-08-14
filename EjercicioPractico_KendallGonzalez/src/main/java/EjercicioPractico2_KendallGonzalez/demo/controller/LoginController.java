package EjercicioPractico2_KendallGonzalez.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("mensaje", "Bienvenido al Cine/Teatro");
        return "inicio/index";
    }

    
    @GetMapping("/contacto")
    public String contacto() {
        return "inicio/contacto";
    }

    
    @GetMapping("/login")
    public String login() {
        return "inicio/login";
    }

    
    @GetMapping("/errores/403")
    public String error403() {
        return "errores/403";
    }
    
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // Retorna la vista 'login.html'
    }
}
