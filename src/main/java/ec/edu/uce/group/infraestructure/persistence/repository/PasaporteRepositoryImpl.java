package ec.edu.uce.group.infraestructure.persistence.repository;

import ec.edu.uce.group.domain.model.Pasaporte;
import ec.edu.uce.group.domain.repositoyry.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PasaporteRepositoryImpl implements PasaporteRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public Pasaporte buscarPorId(Integer id) {
        return this.entityManager.find(Pasaporte.class, id);
    }

    @Override
    public void elimina(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
        this.entityManager.remove(pasaporte);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void insertar(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }

}
