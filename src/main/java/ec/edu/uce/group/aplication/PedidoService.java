package ec.edu.uce.group.aplication;

import ec.edu.uce.group.domain.model.Pedido;
import ec.edu.uce.group.domain.repositoyry.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void insertarPedido(Pedido pedido) {
        this.pedidoRepository.insertar(pedido);
    }

    public void actualizarPedido(Pedido pedido) {
        this.pedidoRepository.actualizar(pedido);
    }

    public void eliminarPedido(Integer id) {
        this.pedidoRepository.elimina(id);
    }

    public Pedido buscarPedidoPorId(Integer id) {
        return this.pedidoRepository.buscarPorId(id);
    }
}
