package mx.edu.utez.eejerciciopracticaexamenuii.service.ticket;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT1.RecursoNoEncontradoException;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT1.ReglaDeNegocioExcepcion;
import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Estado;
import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Prioridad;
import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Ticket;
import mx.edu.utez.eejerciciopracticaexamenuii.model.usuario.Usuario;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.ticket.TicketRepository;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UsuarioRepository usuarioRepository;

    public Ticket crearTicket(Long idUsuario, String descripcion, Prioridad prioridad) {

        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);

        if (usuario.isEmpty()){
            throw new RecursoNoEncontradoException("Usuario no encontrado");
        }

        Usuario usuarioEncontrado = usuario.get();

        if (!Boolean.TRUE.equals(usuarioEncontrado.getActivo())){
            throw new RecursoNoEncontradoException("Usuario Inactivo");
        }
        if (descripcion == null||descripcion.isBlank()){
            throw new RecursoNoEncontradoException("Descripcion no encontrada");
        }
        Ticket ticket = new Ticket();
        ticket.setUsuario(usuarioEncontrado);
        ticket.setPrioridad(prioridad);
        ticket.setDescripcion(descripcion);
        ticket.setEstado(Estado.ABIERTO);

        return ticketRepository.save(ticket);
    }

    public Ticket actualizarEstadoTicket(Long idTicket){
        Optional<Ticket> ticket = ticketRepository.findById(idTicket);

        if (ticket.isEmpty()){
            throw new RecursoNoEncontradoException("Ticket no encontrado");
        }

        Ticket ticketEncontrado = ticket.get();

        if (ticketEncontrado.getEstado() == Estado.ABIERTO) {
            ticketEncontrado.setEstado(Estado.EN_PROCESO);
        } else if (ticketEncontrado.getEstado() == Estado.EN_PROCESO) {
            ticketEncontrado.setEstado(Estado.CERRADO);
        } else {
            throw new RecursoNoEncontradoException("Error, el estado no puede ser cambiado");
        }

        return ticketRepository.save(ticketEncontrado);

    }

    public Ticket reasignarPrioridad(Long idTicket, Prioridad nuevaPrioridad) {
        Optional<Ticket> ticket = ticketRepository.findById(idTicket);

        if (ticket.isEmpty()){
            throw new RecursoNoEncontradoException("Ticket no encontrado");
        }

        Ticket ticketEncontrado = ticket.get();

        if (ticketEncontrado.getEstado()==Estado.CERRADO){
            throw new ReglaDeNegocioExcepcion("No se puede cambiar la prioridad de un ticket cerrado");
        }

        ticketEncontrado.setPrioridad(nuevaPrioridad);

        return ticketRepository.save(ticketEncontrado);

    }
    public List<Ticket> obtenerTicketsUsuario(Long idUsuario) {
        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);

        if (usuario.isEmpty()){
            throw new RecursoNoEncontradoException("Usuario no encontrado");
        }

        return ticketRepository.findByUsuarioId(idUsuario);

    }

}
