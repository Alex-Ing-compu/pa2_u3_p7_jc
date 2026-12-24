package ec.edu.uce.group.aplication;

import ec.edu.uce.group.domain.model.Cliente;
import ec.edu.uce.group.domain.repositoyry.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void insertarCliente(Cliente cliente) {
        this.clienteRepository.insertar(cliente);
    }

    public void actualizarCliente(Cliente cliente) {
        this.clienteRepository.actualizar(cliente);
    }

    public void eliminarCliente(Integer id) {
        this.clienteRepository.elimina(id);
    }

    public Cliente buscarClientePorId(Integer id) {
        return this.clienteRepository.buscarPorId(id);
    }

    

}
