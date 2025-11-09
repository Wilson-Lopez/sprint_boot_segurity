package com.tecsup.spring_boot_segurity.domain.persistence;

import com.tecsup.spring_boot_segurity.domain.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioDao extends JpaRepository<Usuario, Long> {
    Usuario findByUsername(String username);
}
