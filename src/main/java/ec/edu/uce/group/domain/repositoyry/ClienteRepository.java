package ec.edu.uce.group.domain.repositoyry;

import ec.edu.uce.group.domain.model.Cliente;

public interface ClienteRepository {

    public Cliente buscarPorId(Integer id);
    public void elimina(Integer id);
    public void actualizar(Cliente cliente);
    public void insertar(Cliente cliente);

}
