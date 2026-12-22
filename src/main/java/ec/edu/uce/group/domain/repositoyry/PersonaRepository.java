package ec.edu.uce.group.domain.repositoyry;

import ec.edu.uce.group.domain.model.Pasaporte;
import ec.edu.uce.group.domain.model.Persona;

public interface PersonaRepository {

    public Persona buscarPorId(Integer id);
    public void elimina(Integer id);
    public void actualizar(Persona persona);
    public void insertar(Persona persona);

}
