package ec.edu.uce.group;

import java.time.LocalDate;

import ec.edu.uce.group.aplication.PasaporteService;
import ec.edu.uce.group.aplication.PersonaService;
import ec.edu.uce.group.domain.model.Pasaporte;
import ec.edu.uce.group.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;
    public static void main(String[] args){
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Hola Quarkus");

        //insertar persona
        /*
        Persona p1 = new Persona();
        p1.setCedula("1000235688");
        p1.setNombre("Jhon");
        //this.personaService.insertarPersona(p1);
        */


        /*
        //insertar persona con su pasaporte
        Persona p2 = new Persona();
        p2.setCedula("1000235699");
        p2.setNombre("Alex");
        //this.personaService.insertarPersona(p2); //comento pero tnego que generar
                                                    //un desencadenamiento en cascada


        Pasaporte pas2 = new Pasaporte();
        pas2.setFechaEmision(LocalDate.now());
        pas2.setNumero("qwerty1342");
        pas2.setPersona(p2);
        this.pasaporteService.insertarPasaporte(pas2);

        */

        //Persona p = this.personaService.buscarPersonaPorId(4);
        //System.out.println(p);

        
        Pasaporte pasaporte = this.pasaporteService.buscarPasaportePorId(3);
        System.out.println(pasaporte.getNumero());
        System.out.println(pasaporte.getFechaEmision());

        //Persona per = pasaporte.getPersona();
        //System.out.println(per);




        return 0;
    }

}
