package mx.edu.utez.eejerciciopracticaexamenuii.service.cliente;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT2.RecursoNoEncontradoExceptionT2;
import mx.edu.utez.eejerciciopracticaexamenuii.model.cliente.Cliente;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.cliente.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public Cliente desactivarCliente(Long idCliente) {

        Optional<Cliente> cliente = clienteRepository.findById(idCliente);

        if (cliente.isEmpty()){
            throw new RecursoNoEncontradoExceptionT2("Cliente no encontrado");
        }

        Cliente clienteEncontrado = cliente.get();

        clienteEncontrado.setActivo(false);

        return clienteRepository.save(clienteEncontrado);
    }


}
