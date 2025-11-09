package com.tecsup.spring_boot_segurity.services;

import com.tecsup.spring_boot_segurity.domain.entities.Curso;

import java.util.List;

public interface CursoService {
    public List<Curso> listar();
    public void grabar(Curso curso);
    public Curso buscar(Integer id);
    public void eliminar(Integer id);
}