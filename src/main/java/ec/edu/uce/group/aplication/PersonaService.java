package ec.edu.uce.group.aplication;

import ec.edu.uce.group.domain.model.Persona;
import ec.edu.uce.group.domain.repositoyry.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public void insertarPersona(Persona persona) {
        this.personaRepository.insertar(persona);
    }

    public void actualizarPersona(Persona persona) {
        this.personaRepository.actualizar(persona);
    }

    public void eliminarPersona(Integer id) {
        this.personaRepository.elimina(id);
    }
    public Persona buscarPersonaPorId(Integer id) {
        return this.personaRepository.buscarPorId(id);
    }

}
