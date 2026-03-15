package com.biblioteca.repositorio;

import com.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {


    @Query("SELECT u FROM Usuario u WHERE u.activo = true")
    List<Usuario> listarUsuariosActivos();

    @Query("SELECT u FROM Usuario u WHERE u.idUsuario = :id AND u.activo = true")
    Optional<Usuario> buscarUsuarioActivoPorId(@Param("id") Integer id);


}
