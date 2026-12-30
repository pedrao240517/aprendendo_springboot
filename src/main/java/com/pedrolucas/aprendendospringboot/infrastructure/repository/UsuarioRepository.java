package com.pedrolucas.aprendendospringboot.infrastructure.repository;

import com.pedrolucas.aprendendospringboot.infrastructure.entity.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface UsuarioRepository  extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email); /*script de banco de dados pra verificar se email existe*/

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);

}
