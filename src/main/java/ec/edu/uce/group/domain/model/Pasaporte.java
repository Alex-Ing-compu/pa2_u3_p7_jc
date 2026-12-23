package ec.edu.uce.group.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pasaportes")
public class Pasaporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "pasa_id")
    private Integer id;
    @Column(name = "pasa_numero")
    private String numero;
    @Column(name = "pasa_fecha_emision")
    private LocalDate fechaEmision;

    //relacion 
    //este pasapprte tiene una persona
    //no puede vivir sin una persona

    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}, fetch = FetchType.LAZY) //cada vex que persito en casacada
        //para actulizacion utilizamos de esta forma {CascadeType.MERGE, CascadeType.PERSIST} ya sea 
        //hasta para elimnacion REMOVE
    @JoinColumn(name = "pasa_id_persona")//indico la columna con la cual va tener la relacion
    private Persona persona;


    //getters and setter

    public Persona getPersona() {
        return persona;
    }
    public void setPersona(Persona persona) {
        this.persona = persona;
    }


    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    
    @Override
    public String toString() {
        return "Pasaporte [id=" + id + ", numero=" + numero + ", fechaEmision=" + fechaEmision + "]";
    }

    

}
