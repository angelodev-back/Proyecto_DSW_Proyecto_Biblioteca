package com.biblioteca.controller;

import com.biblioteca.model.Usuario;
import com.biblioteca.servicio.IUsuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final IUsuario iUsuario;


    @GetMapping("/listar")
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(iUsuario.findAll());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Integer id) {
        return iUsuario.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/guardar")
    public ResponseEntity<Usuario> guardar(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = iUsuario.save(usuario);
        return new ResponseEntity<>(nuevoUsuario, HttpStatus.CREATED);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Integer id,
                                              @RequestBody Usuario usuario) {
        try {
            Usuario usuarioActualizado = iUsuario.update(id, usuario);
            return ResponseEntity.ok(usuarioActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        try {
            iUsuario.delete(id);
            return ResponseEntity.ok("Usuario eliminado lógicamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/estado/{id}")
    public ResponseEntity<Usuario> cambiarEstado(@PathVariable Integer id,
                                                 @RequestParam String estado) {
        try {

            if (!estado.equalsIgnoreCase("ACTIVO") &&
                    !estado.equalsIgnoreCase("BLOQUEADO")) {
                return ResponseEntity.badRequest().build();
            }

            Usuario usuario = iUsuario.cambiarEstado(id, estado);
            return ResponseEntity.ok(usuario);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
