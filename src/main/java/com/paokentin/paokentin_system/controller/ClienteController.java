package com.paokentin.paokentin_system.controller;

import com.paokentin.paokentin_system.repository.FornadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private FornadaRepository fornadaRepository;

    @GetMapping
    public String mostrarFornadas(Model model) {
        model.addAttribute("fornadas", fornadaRepository.findUltimasFornadasPorPao());
        return "cliente/fornadas";
    }
}