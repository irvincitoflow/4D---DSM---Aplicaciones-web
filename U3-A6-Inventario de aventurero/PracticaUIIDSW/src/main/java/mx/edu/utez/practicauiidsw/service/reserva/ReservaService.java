package mx.edu.utez.practicauiidsw.service.reserva;

import mx.edu.utez.practicauiidsw.exception.RecursoNoEncontradoException;
import mx.edu.utez.practicauiidsw.exception.ReglaDeNegocioException;
import mx.edu.utez.practicauiidsw.model.reserva.Estado;
import mx.edu.utez.practicauiidsw.model.reserva.Reserva;
import mx.edu.utez.practicauiidsw.model.sala.Sala;
import mx.edu.utez.practicauiidsw.repository.reserva.ReservaRepository;
import mx.edu.utez.practicauiidsw.repository.sala.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    public ReservaService(ReservaRepository reservaRepository, SalaRepository salaRepository) {
        this.reservaRepository = reservaRepository;
        this.salaRepository = salaRepository;
    }

    public Reserva crearReservacion(Long idSala, String motivo,Integer personas){

        Optional<Sala> sala = salaRepository.findById(idSala);

        if (sala.isEmpty()){
            throw new RecursoNoEncontradoException("Sala no encontrada");
        }

        Sala salaEncontrada = sala.get();

        if (!Boolean.TRUE.equals(salaEncontrada.getDisponible())){
            throw new ReglaDeNegocioException("La sala no se encuentra disponible");
        }
        if (motivo.isBlank()){
            throw new ReglaDeNegocioException("Error, el motivo no puede estar vacio");
        }
        if (personas==null||personas<=0){
            throw new ReglaDeNegocioException("Error, no se puede reservar una sala sin personas, al menos debe ser 1 persona");
        }

        Reserva reserva = new Reserva();
        reserva.setSala(salaEncontrada);
        reserva.setMotivo(motivo);
        reserva.setPersonas(personas);
        reserva.setEstado(Estado.PENDIENTE);

        return reservaRepository.save(reserva);
    }

    public Reserva confirmarReservcaion(Long idReserva){

        Optional<Reserva> reserva = reservaRepository.findById(idReserva);

        if (reserva.isEmpty()){
            throw new RecursoNoEncontradoException("Reservacion no encontrada");
        }

        Reserva reservacionEncontrada = reserva.get();

        if (reservacionEncontrada.getEstado()==Estado.CONFIRMADA||reservacionEncontrada.getEstado()==Estado.CANCELADA){
            throw new ReglaDeNegocioException("Error, No se puede modificar la reservcaion");
        }

        reservacionEncontrada.setEstado(Estado.CONFIRMADA);

        return reservaRepository.save(reservacionEncontrada);

    }

    public Reserva cancelarReservacion(Long idReservacion){
        Optional<Reserva> reserva = reservaRepository.findById(idReservacion);

        if (reserva.isEmpty()){
            throw new RecursoNoEncontradoException("Reservacion no encontrada");
        }

        Reserva reservacionEncontrada = reserva.get();

        if (reservacionEncontrada.getEstado()==Estado.PENDIENTE){
            reservacionEncontrada.setEstado(Estado.CANCELADA);
        } else if (reservacionEncontrada.getEstado()== Estado.CONFIRMADA) {
            reservacionEncontrada.setEstado(Estado.CANCELADA);
        }else {
            throw new ReglaDeNegocioException("Error, no se puede cancelar la reservacion");
        }

        return reservaRepository.save(reservacionEncontrada);

    }

    public Reserva cambiarNumeroDePersonas(Long idSala, Integer personas){
        Optional<Reserva> reserva = reservaRepository.findById(idSala);

        if (reserva.isEmpty()){
            throw new RecursoNoEncontradoException("Reservacion no encontrada");
        }

        Reserva reservacionEncontrada = reserva.get();

        if (personas == null || personas <= 0){
            throw new ReglaDeNegocioException("El numero de personas debe ser mayor a 0");
        }
        if (personas > reservacionEncontrada.getSala().getCapacidad()){
            throw new ReglaDeNegocioException("Las personas no pueden pasar la capacidad de la sala");
        }

        reservacionEncontrada.setPersonas(personas);

        return reservaRepository.save(reservacionEncontrada);

    }

    public List<Reserva> obtenerReservasSala(Long idSala){
        Optional<Sala> sala = salaRepository.findById(idSala);
        if (sala.isEmpty()){
            throw new RecursoNoEncontradoException("Sala no encontrada");
        }
        return reservaRepository.findBySalaId(idSala);
    }

    


}
