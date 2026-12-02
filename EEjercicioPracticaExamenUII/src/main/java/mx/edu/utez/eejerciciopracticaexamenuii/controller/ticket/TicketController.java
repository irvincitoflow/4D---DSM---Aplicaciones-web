package mx.edu.utez.eejerciciopracticaexamenuii.controller.ticket;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.controller.ticket.dto.CrearTicketRequest;
import mx.edu.utez.eejerciciopracticaexamenuii.controller.ticket.dto.ReasignarPrioridadRequest;
import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Ticket;
import mx.edu.utez.eejerciciopracticaexamenuii.service.ticket.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;
    @PostMapping
    public ResponseEntity<Ticket> crearTicket(@Valid @RequestBody CrearTicketRequest request) {
        Ticket ticket = ticketService.crearTicket(
                request.getIdUsuario(),
                request.getDescripcion(),
                request.getPrioridad());
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Ticket> actualizarEstado(@PathVariable Long id) {
        Ticket ticket = ticketService.actualizarEstadoTicket(id);
        return ResponseEntity.status(HttpStatus.OK).body(ticket);
    }
    @PatchMapping("/{id}/prioridad")
    public ResponseEntity<Ticket> reasignarPrioridad(@PathVariable Long id, @Valid @RequestBody ReasignarPrioridadRequest request) {
        Ticket ticket = ticketService.reasignarPrioridad(id, request.getPrioridad());
        return ResponseEntity.status(HttpStatus.OK).body(ticket);
    }
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Ticket>> obtenerTicketsUsuario(@PathVariable Long idUsuario) {
        List<Ticket> tickets = ticketService.obtenerTicketsUsuario(idUsuario);
        return ResponseEntity.status(HttpStatus.OK).body(tickets);
    }

}