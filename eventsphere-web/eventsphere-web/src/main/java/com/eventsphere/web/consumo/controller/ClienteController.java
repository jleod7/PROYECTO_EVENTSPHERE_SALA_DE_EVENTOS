package com.eventsphere.web.consumo.controller;

import com.eventsphere.web.consumo.model.dto.request.ClienteRequestDTO;
import com.eventsphere.web.consumo.service.IClienteService;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final IClienteService clienteService;

    public ClienteController(IClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteService.listar());
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("cliente", new ClienteRequestDTO());
        return "clientes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute @NonNull ClienteRequestDTO dto,
                          RedirectAttributes ra) {
        try {
            clienteService.crear(dto);
            ra.addFlashAttribute("mensaje", "Cliente creado correctamente");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/clientes";
    }
}