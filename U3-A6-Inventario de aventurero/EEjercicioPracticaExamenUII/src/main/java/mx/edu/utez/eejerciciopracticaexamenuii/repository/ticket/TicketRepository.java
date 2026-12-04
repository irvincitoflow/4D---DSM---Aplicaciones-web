package mx.edu.utez.eejerciciopracticaexamenuii.repository.ticket;

import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket> findByUsuarioId(Long idUsuario);
}
