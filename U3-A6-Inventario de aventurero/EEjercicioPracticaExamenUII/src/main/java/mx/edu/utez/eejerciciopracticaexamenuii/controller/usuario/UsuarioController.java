package mx.edu.utez.eejerciciopracticaexamenuii.controller.usuario;

import lombok.RequiredArgsConstructor;
import mx.edu.utez.eejerciciopracticaexamenuii.model.usuario.Usuario;
import mx.edu.utez.eejerciciopracticaexamenuii.service.usuario.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Usuario> desactivarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioService.desactivarUsuario(id);
        return ResponseEntity.status(HttpStatus.OK).body(usuario);
    }
}