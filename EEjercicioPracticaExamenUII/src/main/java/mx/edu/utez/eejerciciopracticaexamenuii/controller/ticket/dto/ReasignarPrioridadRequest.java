package mx.edu.utez.eejerciciopracticaexamenuii.controller.ticket.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import mx.edu.utez.eejerciciopracticaexamenuii.model.ticket.Prioridad;

@Data
public class ReasignarPrioridadRequest {

    @NotNull(message = "La prioridad es obligatoria")
    private Prioridad prioridad;
}