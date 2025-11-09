package com.tecsup.spring_boot_segurity.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tecsup.spring_boot_segurity.domain.entities.Curso;
import com.tecsup.spring_boot_segurity.domain.persistence.CursoDao;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoDao cursoDao; // ✅ Esto sí va

    @Override
    public List<Curso> listar() {
        return cursoDao.findAll(); // ✅ Usa el DAO
    }

    @Override
    public void grabar(Curso curso) {
        cursoDao.save(curso);
    }

    @Override
    public Curso buscar(Integer id) {
        return cursoDao.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        cursoDao.deleteById(id);
    }
}
