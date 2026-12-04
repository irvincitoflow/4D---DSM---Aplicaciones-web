package mx.edu.utez.eejerciciopracticaexamenuii.service.pedido;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT2.RecursoNoEncontradoExceptionT2;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT2.ReglaDeNegocioExceptionT2;
import mx.edu.utez.eejerciciopracticaexamenuii.model.cliente.Cliente;
import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.Entrega;
import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.EstadoPedido;
import mx.edu.utez.eejerciciopracticaexamenuii.model.pedido.Pedido;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.cliente.ClienteRepository;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.pedido.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;

    public Pedido crearPedido(Long idCliente, String descripcion, Double total, Entrega tipoEntrega){

        Optional<Cliente> cliente = clienteRepository.findById(idCliente);

        if (cliente.isEmpty()){
            throw new RecursoNoEncontradoExceptionT2("Cliente no encontrado");
        }

        Cliente clienteEncontrado = cliente.get();

        if (!Boolean.TRUE.equals(clienteEncontrado.getActivo())){
            throw new ReglaDeNegocioExceptionT2("Error, El cliente no esta Activo");

        }
        if (descripcion==null||descripcion.isBlank()){
            throw new ReglaDeNegocioExceptionT2("Error, La descripcion no puede ser null o estar vacia");
        }
        if (total == null || total <= 0) {
            throw new ReglaDeNegocioExceptionT2("El total debe ser mayor a 0");
        }

        Pedido pedido= new Pedido();
        pedido.setCliente(clienteEncontrado);
        pedido.setDescripcion(descripcion);
        pedido.setTotal(total);
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setTipoEntrega(tipoEntrega);

        return pedidoRepository.save(pedido);
    }

    public Pedido avanzarEstadoPedido(Long idPedido){
        Optional<Pedido> pedido = pedidoRepository.findById(idPedido);

        if (pedido.isEmpty()){
            throw new RecursoNoEncontradoExceptionT2("Pedido no encontrado");
        }

        Pedido pedidoEncontrado = pedido.get();

        if (pedidoEncontrado.getEstado()==EstadoPedido.ENTREGADO){
            throw new ReglaDeNegocioExceptionT2("Error, no se puede modificar un pedido entregado");

        }
        if (pedidoEncontrado.getEstado()==EstadoPedido.PENDIENTE){
            pedidoEncontrado.setEstado(EstadoPedido.PREPARANDO);
        }else if (pedidoEncontrado.getEstado()==EstadoPedido.PREPARANDO){
            pedidoEncontrado.setEstado(EstadoPedido.ENTREGADO);
        }
        return pedidoRepository.save(pedidoEncontrado);
    }

    public Pedido cambiarTipoDeEntrega(Long idPedido){
        Optional<Pedido> pedido = pedidoRepository.findById(idPedido);

        if (pedido.isEmpty()){
            throw new RecursoNoEncontradoExceptionT2("Pedido no encontrado");
        }

        Pedido pedidoEncontrado = pedido.get();

        if (pedidoEncontrado.getEstado() == EstadoPedido.ENTREGADO){
            throw new ReglaDeNegocioExceptionT2("No se puede cambiar la entrega de un pedido entregado");
        }

        if (pedidoEncontrado.getTipoEntrega() == Entrega.DOMICILIO){
            pedidoEncontrado.setTipoEntrega(Entrega.RECOGER);
        } else {
            pedidoEncontrado.setTipoEntrega(Entrega.DOMICILIO);
        }

        return pedidoRepository.save(pedidoEncontrado);
    }

    public List<Pedido> obtenerPedidosCliente(Long idCliente){
        Optional<Cliente> cliente = clienteRepository.findById(idCliente);

        if (cliente.isEmpty()){
            throw new RecursoNoEncontradoExceptionT2("Cliente no encontrado");
        }
        return pedidoRepository.findByClienteId(idCliente);
    }


}
