package mx.edu.utez.practicauiidsw.repository.reserva;

import mx.edu.utez.practicauiidsw.model.reserva.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva,Long> {
    List<Reserva> findBySalaId(Long idSala);
}
