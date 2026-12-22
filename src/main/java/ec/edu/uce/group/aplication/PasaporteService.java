package ec.edu.uce.group.aplication;

import ec.edu.uce.group.domain.model.Pasaporte;
import ec.edu.uce.group.domain.repositoyry.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;

    public void insertarPasaporte(Pasaporte pasaporte) {
        this.pasaporteRepository.insertar(pasaporte);
    }

    public void actualizarPasaporte(Pasaporte pasaporte) {
        this.pasaporteRepository.actualizar(pasaporte);
    }

    public void eliminarPasaporte(Integer id) {
        this.pasaporteRepository.elimina(id);
    }

    public Pasaporte buscarPasaportePorId(Integer id) {
        return this.pasaporteRepository.buscarPorId(id);
    }

    
}
