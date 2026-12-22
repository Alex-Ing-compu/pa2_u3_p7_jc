package ec.edu.uce.group.domain.repositoyry;

import ec.edu.uce.group.domain.model.Pasaporte;

public interface PasaporteRepository {

    public Pasaporte buscarPorId(Integer id);
    public void elimina(Integer id);
    public void actualizar(Pasaporte pasaporte);
    public void insertar(Pasaporte pasaporte);


}
