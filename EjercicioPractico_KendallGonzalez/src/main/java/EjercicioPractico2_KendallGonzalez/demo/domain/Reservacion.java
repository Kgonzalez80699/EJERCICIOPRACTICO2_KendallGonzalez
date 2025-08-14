package EjercicioPractico2_KendallGonzalez.demo.domain;
import java.io.Serializable;
import java.util.Date;
import java.util.function.Function;
import javax.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;

@Data
@Entity
@Table(name = "Reservacion")
public class Reservacion implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservacion;
    
    private Date diaPelicula;
    private double hora;
    private String lugar;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "function_id", nullable = false)
    private Function function;

    public Reservacion(Date diaPelicula, double hora, String lugar) {
        this.diaPelicula = diaPelicula;
        this.hora = hora;
        this.lugar = lugar;
    }

    public Reservacion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Long getIdReservacion() {
        return idReservacion;
    }

    public void setId(Long idR) {
        this.idReservacion = idR;
    }

    public Date getDiaPelicula() {
        return diaPelicula;
    }

    public void setDiaPelicula(Date diaPelicula) {
        this.diaPelicula = diaPelicula;
    }

    public double getHora() {
        return hora;
    }

    public void setHora(double hora) {
        this.hora = hora;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public void setFuncion(Funcion funcion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setUser(User user) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Object getCostoTotal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Object getFuncion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
