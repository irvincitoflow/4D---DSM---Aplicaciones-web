package mx.edu.utez.eejerciciopracticaexamenuii.controller.pedido;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.controller.pedido.dto.CrearPedidoRequest;
import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.Pedido;
import mx.edu.utez.eejerciciopracticaexamenuii.service.pedido.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Pedido> crearPedido(@Valid @RequestBody CrearPedidoRequest request) {
        Pedido pedido = pedidoService.crearPedido(
                request.getIdCliente(),
                request.getDescripcion(),
                request.getTotal(),
                request.getTipoEntrega());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Pedido> avanzarEstado(@PathVariable Long id) {
        Pedido pedido = pedidoService.avanzarEstadoPedido(id);
        return ResponseEntity.status(HttpStatus.OK).body(pedido);
    }

    @PatchMapping("/{id}/entrega")
    public ResponseEntity<Pedido> cambiarEntrega(@PathVariable Long id) {
        Pedido pedido = pedidoService.cambiarTipoDeEntrega(id);
        return ResponseEntity.status(HttpStatus.OK).body(pedido);
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Pedido>> obtenerPedidosCliente(@PathVariable Long idCliente) {
        List<Pedido> pedidos = pedidoService.obtenerPedidosCliente(idCliente);
        return ResponseEntity.status(HttpStatus.OK).body(pedidos);
    }
}
