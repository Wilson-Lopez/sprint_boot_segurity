package com.tecsup.spring_boot_segurity.domain.persistence;

import com.tecsup.spring_boot_segurity.domain.entities.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoDao extends JpaRepository<Curso,Integer> {
}
