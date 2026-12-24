package ec.edu.uce.group.infraestructure.persistence.repository;

import ec.edu.uce.group.domain.model.Pedido;
import ec.edu.uce.group.domain.repositoyry.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository{

    @Inject
    private EntityManager entityManager;

   @Override
    public Pedido buscarPorId(Integer id) {
        return this.entityManager.find(Pedido.class, id);
    }

    @Override
    public void elimina(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        this.entityManager.remove(pedido);
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void insertar(Pedido pedido) {
        this.entityManager.persist(pedido);
    }
}
