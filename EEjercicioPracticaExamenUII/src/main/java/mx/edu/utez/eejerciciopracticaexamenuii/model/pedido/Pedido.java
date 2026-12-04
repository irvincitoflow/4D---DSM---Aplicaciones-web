package mx.edu.utez.eejerciciopracticaexamenuii.model.pedido;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mx.edu.utez.eejerciciopracticaexamenuii.model.cliente.Cliente;

@Entity
@Table(name = "pedido")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private Double total;

    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;
    @Enumerated(EnumType.STRING)
    private Entrega tipoEntrega;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

}
