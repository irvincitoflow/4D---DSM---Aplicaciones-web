package mx.edu.utez.eejerciciopracticaexamenuii.repository.usuario;

import mx.edu.utez.eejerciciopracticaexamenuii.model.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
}
