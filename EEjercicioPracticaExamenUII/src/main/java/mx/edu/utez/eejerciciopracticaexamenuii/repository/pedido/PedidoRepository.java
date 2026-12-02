package mx.edu.utez.eejerciciopracticaexamenuii.repository.pedido;

import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
    List<Pedido> findByClienteId(Long idCliente);
}
