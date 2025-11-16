package com.malaquias.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.malaquias.ventas.entity.Usuario;

public interface UsuarioRepository extends  JpaRepository<Usuario, Long>  {

}
