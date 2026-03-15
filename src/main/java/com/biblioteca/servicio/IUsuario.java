package com.biblioteca.servicio;

import com.biblioteca.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuario {

    List<Usuario> findAll();

    Optional<Usuario> findById(Integer id);

    Usuario save (Usuario usuario);

    Usuario update(Integer id, Usuario usuario);

    void delete(Integer id);

    Usuario cambiarEstado(Integer id, String estado);

}
