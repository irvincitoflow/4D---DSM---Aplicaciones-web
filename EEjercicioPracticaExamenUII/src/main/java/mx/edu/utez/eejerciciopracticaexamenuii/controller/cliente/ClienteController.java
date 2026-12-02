package mx.edu.utez.eejerciciopracticaexamenuii.controller.cliente;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.model.cliente.Cliente;
import mx.edu.utez.eejerciciopracticaexamenuii.service.cliente.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService clienteService;

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Cliente> desactivarCliente(@PathVariable Long id) {
        Cliente cliente = clienteService.desactivarCliente(id);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }
}
