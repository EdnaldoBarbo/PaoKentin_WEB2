package com.paokentin.paokentin_system.controller;

import com.paokentin.paokentin_system.repository.FornadaRepository;
import com.paokentin.paokentin_system.repository.PaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/padeiro")
public class FornoController {

    @Autowired
    private PaoRepository paoRepository;

    @Autowired
    private FornadaRepository fornadaRepository;

    @GetMapping
    public String listarPães(Model model) {
        model.addAttribute("paes", paoRepository.findAll());
        return "padeiro/forno";
    }

    @PostMapping("/iniciar")
    public String iniciarFornada(@RequestParam("paoId") int paoId, RedirectAttributes redirectAttributes) {
        fornadaRepository.save(paoId);
        redirectAttributes.addFlashAttribute("mensagem", "Fornada iniciada com sucesso!");
        return "redirect:/padeiro";
    }
}