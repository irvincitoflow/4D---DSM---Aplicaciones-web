package mx.edu.utez.eejerciciopracticaexamenuii.repository.cliente;

import mx.edu.utez.eejerciciopracticaexamenuii.model.cliente.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
