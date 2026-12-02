package mx.edu.utez.practicauiidsw.controller.reserva;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import mx.edu.utez.practicauiidsw.controller.reserva.dto.CrearReservaRequest;
import mx.edu.utez.practicauiidsw.model.reserva.Reserva;
import mx.edu.utez.practicauiidsw.service.reserva.ReservaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservaciones")
@AllArgsConstructor
public class ReservaController {
    //instanciar el service
    private final ReservaService reservaService;


    @PostMapping
    public ResponseEntity<Reserva> crearReservacion(@Valid@RequestBody CrearReservaRequest reservaRequest){
        Reserva reserva = new Reserva(
          reservaRequest.getIdSala(),
          reservaRequest.getMotivo(),
          reservaRequest.getPersonas(),
          reservaRequest
        );
    }


}
