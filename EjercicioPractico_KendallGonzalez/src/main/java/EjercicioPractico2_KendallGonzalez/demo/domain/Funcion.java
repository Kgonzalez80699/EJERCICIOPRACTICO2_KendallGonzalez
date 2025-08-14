package EjercicioPractico2_KendallGonzalez.demo.domain;
//import java.util.Date;
import java.io.Serializable;
import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Funcion")
public class Funcion implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFuncion;
    
    private int numSala;
    private double precio;

    public Funcion(int numSala, double precio) {
        this.numSala = numSala;
        this.precio = precio;
    }

    public Long getId() {
        return idFuncion;
    }

    public void setId(Long idF) {
        this.idFuncion = idF;
    }

    public int getNumSala() {
        return numSala;
    }

    public void setNumSala(int numSala) {
        this.numSala = numSala;
    }
    
    public double getPrecio(){
        return precio;
    }
    
    public void setPrecio(double precio){
        this.precio = precio;
    }

    public int getCuposDisponibles() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setCuposDisponibles(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
