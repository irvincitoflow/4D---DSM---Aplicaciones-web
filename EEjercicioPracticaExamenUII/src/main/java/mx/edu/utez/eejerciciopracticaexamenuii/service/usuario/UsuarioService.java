package mx.edu.utez.eejerciciopracticaexamenuii.service.usuario;


import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.exception.exceptionT1.RecursoNoEncontradoException;
import mx.edu.utez.eejerciciopracticaexamenuii.model.usuario.Usuario;
import mx.edu.utez.eejerciciopracticaexamenuii.repository.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    //el private sirve para que solo se acceda a el dentro de la clase
    //el final indica que solo se le puede asignar un valor una unica vez y despues
    //no se puede cambiar la referencia
    //Usuario repository es el objeto que necesitamos y el que le sigue el nombre que le asignamos
    private final UsuarioRepository usuarioRepository;

    public Usuario desactivarUsuario(Long idUsuario){

        Optional<Usuario> usuario = usuarioRepository.findById(idUsuario);

        if (usuario.isEmpty()){
            throw new RecursoNoEncontradoException("Usuario no encontrado");
        }

        Usuario usuarioEncontrado = usuario.get();

        usuarioEncontrado.setActivo(false);

        return usuarioRepository.save(usuarioEncontrado);
    }

    


}
