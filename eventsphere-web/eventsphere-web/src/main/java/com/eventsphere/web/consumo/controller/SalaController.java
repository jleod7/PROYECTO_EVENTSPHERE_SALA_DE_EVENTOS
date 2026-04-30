package com.eventsphere.web.consumo.controller;

import com.eventsphere.web.consumo.model.dto.request.SalaRequestDTO;
import com.eventsphere.web.consumo.service.ISalaService;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/salas")
public class SalaController {

    private final ISalaService salaService;

    public SalaController(ISalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("salas", salaService.listar());
        return "salas/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("sala", new SalaRequestDTO());
        return "salas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute @NonNull SalaRequestDTO dto,
                          RedirectAttributes ra) {
        try {
            salaService.crear(dto);
            ra.addFlashAttribute("mensaje", "Sala creada correctamente");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/salas";
    }
}