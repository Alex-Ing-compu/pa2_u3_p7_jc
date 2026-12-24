package ec.edu.uce.group;

import java.time.LocalDate;
import java.util.Arrays;

import ec.edu.uce.group.aplication.ClienteService;
import ec.edu.uce.group.aplication.PasaporteService;
import ec.edu.uce.group.aplication.PedidoService;
import ec.edu.uce.group.aplication.PersonaService;
import ec.edu.uce.group.domain.model.Cliente;
import ec.edu.uce.group.domain.model.Pasaporte;
import ec.edu.uce.group.domain.model.Pedido;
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

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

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


        //REALACION DE UNO A MUCHOS
        
        Cliente cliente = new Cliente();
cliente.setCedula("1000235688");
cliente.setNombre("Jhon");

Pedido pedido1 = new Pedido();
pedido1.setFecha(LocalDate.now());
pedido1.setNumero("123456789");

Pedido pedido2 = new Pedido();
pedido2.setFecha(LocalDate.now());
pedido2.setNumero("987654321");

Pedido pedido3 = new Pedido();
pedido3.setFecha(LocalDate.now());
pedido3.setNumero("456789123");


pedido1.setCliente(cliente);
pedido2.setCliente(cliente);
pedido3.setCliente(cliente);

cliente.setPedidos(Arrays.asList(pedido1, pedido2, pedido3));

// Guardar el cliente
this.clienteService.insertarCliente(cliente);


        return 0;
    }

}
