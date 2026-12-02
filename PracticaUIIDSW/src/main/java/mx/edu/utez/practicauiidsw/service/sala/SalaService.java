package mx.edu.utez.practicauiidsw.service.sala;

import mx.edu.utez.practicauiidsw.exception.RecursoNoEncontradoException;
import mx.edu.utez.practicauiidsw.model.sala.Sala;
import mx.edu.utez.practicauiidsw.repository.sala.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SalaService {
    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public Sala deshabilidarSala(Long idSala){
        Optional<Sala> sala = salaRepository.findById(idSala);

        if (sala.isEmpty()){
            throw new RecursoNoEncontradoException("Sala no encontrada");
        }
        Sala salaEncontrada = sala.get();
        salaEncontrada.setDisponible(false);
        return salaRepository.save(salaEncontrada);
    }

}
