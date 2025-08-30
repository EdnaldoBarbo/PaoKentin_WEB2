package com.paokentin.paokentin_system.controller;

import com.paokentin.paokentin_system.model.Pao;
import com.paokentin.paokentin_system.repository.PaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dono")
public class PaoController {

    @Autowired
    private PaoRepository paoRepository;

    @GetMapping("/paes")
    public String listar(Model model) {
        model.addAttribute("paes", paoRepository.findAll());
        return "dono/lista";
    }

    @GetMapping("/paes/novo")
    public String novo(Model model) {
        model.addAttribute("pao", new Pao());
        return "dono/form";
    }

    @PostMapping("/paes/salvar")
    public String salvar(@ModelAttribute Pao pao, RedirectAttributes redirectAttributes) {
        paoRepository.save(pao);
        redirectAttributes.addFlashAttribute("mensagem", "Pão cadastrado com sucesso!");
        return "redirect:/dono/paes";
    }
}