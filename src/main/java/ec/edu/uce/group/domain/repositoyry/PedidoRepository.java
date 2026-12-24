package ec.edu.uce.group.domain.repositoyry;

import ec.edu.uce.group.domain.model.Pedido;

public interface PedidoRepository {

    public Pedido buscarPorId(Integer id);
    public void elimina(Integer id);
    public void actualizar(Pedido pedido);
    public void insertar(Pedido pedido);
    
}
