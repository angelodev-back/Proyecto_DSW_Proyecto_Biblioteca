package com.biblioteca.servicio;

import com.biblioteca.model.Usuario;
import com.biblioteca.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService implements IUsuario{

    private final UsuarioRepositorio usuarioRepositorio;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepositorio.listarUsuariosActivos();
    }

    @Override
    public Optional<Usuario> findById(Integer id) {
        return usuarioRepositorio.buscarUsuarioActivoPorId(id);
    }

    @Override
    public Usuario save(Usuario usuario) {
        if (usuario.getEstado() == null || usuario.getEstado().isBlank()) {
            usuario.setEstado("ACTIVO");
        }
        if (usuario.getActivo() == null) {
            usuario.setActivo(true);
        }
        return usuarioRepositorio.save(usuario);
    }


    @Override
    public Usuario update(Integer id, Usuario usuario) {

        return usuarioRepositorio.findById(id)
                .map(u -> {
                    u.setDni(usuario.getDni());
                    u.setNombre(usuario.getNombre());
                    u.setApellido(usuario.getApellido());
                    u.setEmail(usuario.getEmail());
                    u.setPassword(usuario.getPassword());
                    u.setRol(usuario.getRol());
                    u.setEstado(usuario.getEstado());
                    u.setActivo(usuario.getActivo());

                    return usuarioRepositorio.save(u);

                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public void delete(Integer id) {
        Usuario usuario = usuarioRepositorio.buscarUsuarioActivoPorId(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setActivo(false);
        usuarioRepositorio.save(usuario);
    }

    @Override
    public Usuario cambiarEstado(Integer id, String estado) {
        Usuario usuario = usuarioRepositorio.buscarUsuarioActivoPorId(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setEstado(estado.toUpperCase());
        return usuarioRepositorio.save(usuario);
    }
}

