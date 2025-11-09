package com.tecsup.spring_boot_segurity.controllers;

import java.util.Map;

import com.tecsup.spring_boot_segurity.domain.entities.Curso;
import com.tecsup.spring_boot_segurity.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.bind.annotation.SessionAttributes;
import jakarta.validation.Valid;

@Controller
@SessionAttributes("curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de cursos");
        model.addAttribute("cursos", cursoService.listar());
        return "listar";
    }

    @Secured("ROLE_ADMIN")
    @RequestMapping(value = "/form")
    public String crear(Map<String, Object> model) {
        Curso curso = new Curso();
        model.put("curso", curso);
        return "form";
    }

    @Secured("ROLE_ADMIN")
    @RequestMapping(value = "/form/{id}")
    public String editar(@PathVariable(value = "id") Integer id, Map<String, Object> model) {
        Curso curso = null;

        if (id > 0) {
            curso = cursoService.buscar(id);
        } else {
            return "redirect:/listar";
        }

        model.put("curso", curso);
        return "form";
    }

    @RequestMapping(value = "/form", method = RequestMethod.POST)
    public String guardar(@Valid Curso curso, BindingResult result, Model model, SessionStatus status) {
        if (result.hasErrors()) {
            return "form";
        }

        cursoService.grabar(curso);
        status.setComplete();
        return "redirect:/listar";
    }

    @Secured("ROLE_ADMIN")
    @RequestMapping(value = "/eliminar/{id}")
    public String eliminar(@PathVariable(value = "id") Integer id) {
        if (id > 0) {
            cursoService.eliminar(id);
        }
        return "redirect:/listar";
    }

    @RequestMapping(value = "/ver")
    public String ver(Model model) {
        model.addAttribute("titulo", "Lista de cursos");
        model.addAttribute("cursos", cursoService.listar());
        return "curso/ver";
    }
}
