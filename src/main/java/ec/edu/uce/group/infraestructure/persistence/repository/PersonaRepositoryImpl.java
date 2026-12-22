package ec.edu.uce.group.infraestructure.persistence.repository;

import ec.edu.uce.group.domain.model.Persona;
import ec.edu.uce.group.domain.repositoyry.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Persona buscarPorId(Integer id) {
        return this.entityManager.find(Persona.class, id);
    }

    @Override
    public void elimina(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id);
        this.entityManager.remove(persona);
        
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void insertar(Persona persona) {
        this.entityManager.persist(persona);
    }

}
