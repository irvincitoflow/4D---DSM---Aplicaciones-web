package mx.edu.utez.eejerciciopracticaexamenuii.controller.pedido.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.Entrega;

@Data
public class CrearPedidoRequest {
    @NotNull(message = "El Cliente es obligatorio")
    private Long idCliente;

    @NotBlank(message = "La descripcion no puede estar vacia")
    private String descripcion;

    @NotNull(message = "El total no puede ser null")
    @Positive(message = "El total debe ser mayor o igual 0")
    private Double total;

    @NotNull(message = "El tipo de entrga no puede estar vacio")
    private Entrega tipoEntrega;

}
