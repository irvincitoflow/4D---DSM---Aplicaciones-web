package mx.edu.utez.practicauiidsw.controller.reserva.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CrearReservaRequest {

    @NotNull(message = "El id de la sala es obligatorio")
    private Long idSala;

    @NotBlank(message = "El motivo no puede estar vacio")
    private String motivo;

    @NotNull(message = "El numero de personas no puede ser null")
    @Positive(message = "El numero de personas no puede ser menor a 0")
    private Integer personas;




}
