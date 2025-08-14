package EjercicioPractico2_KendallGonzalez.demo.controller;
import EjercicioPractico2_KendallGonzalez.demo.domain.Reservacion;
import EjercicioPractico2_KendallGonzalez.demo.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/Reservacion")
public class ReservacionController {
    @Autowired
    private ReservacionService reservacionService;
    
    @GetMapping("/mis-reservas")
    public String verMisReservas(Model model) {
        model.addAttribute("reservas", reservacionService.getReservasDelUsuarioActual());
        return "reservas/misReservas";
    }

    
    @GetMapping("/nueva")
    public String nuevaReserva(Reservacion reservacion) {
        return "reservas/modificar";
    }

    
    @PostMapping("/guardar")
    public String guardarReserva(Reservacion reservacion) {
        reservacionService.save(reservacion);
        return "redirect:/reservas/mis-reservas";
    }

    
    @GetMapping("/cancelar/{id}")
    public String cancelarReserva(@PathVariable("id") Long idReserva) {
        reservacionService.delete(idReserva);
        return "redirect:/reservas/mis-reservas";
    }
    
    @GetMapping("/reservar/{id}")
    public String realizarReserva(@PathVariable("id") Long funcionId, RedirectAttributes ra) {
        boolean exito = reservacionService.reservarFuncion(funcionId); // Lógica de reserva en el servicio

        if (exito) {
            ra.addFlashAttribute("mensaje", "La reserva se realizó con éxito.");
            ra.addFlashAttribute("tipo", "success");
        } else {
            ra.addFlashAttribute("mensaje", "No se pudo realizar la reserva. Intente de nuevo.");
            ra.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/reserva-estado"; // Redirige a la página de estado
    }

    @GetMapping("/reserva-estado")
    public String mostrarEstadoReserva() {
        return "reserva-estado"; // Retorna el nombre de la vista
    }
}
