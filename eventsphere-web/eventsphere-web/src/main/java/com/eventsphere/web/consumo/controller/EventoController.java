package com.eventsphere.web.consumo.controller;

import com.eventsphere.web.consumo.model.dto.request.EventoRequestDTO;
import com.eventsphere.web.consumo.service.IClienteService;
import com.eventsphere.web.consumo.service.IEventoService;
import com.eventsphere.web.consumo.service.ISalaService;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/eventos")
public class EventoController {

    private final IEventoService eventoService;
    private final ISalaService salaService;
    private final IClienteService clienteService;

    public EventoController(IEventoService eventoService,
                             ISalaService salaService,
                             IClienteService clienteService) {
        this.eventoService = eventoService;
        this.salaService = salaService;
        this.clienteService = clienteService;
    }

    @GetMapping
    public String listar(Model model, RedirectAttributes ra) {
        try {
            model.addAttribute("eventos", eventoService.listarMesActual());
            model.addAttribute("salas", salaService.listar());
        } catch (Exception e) {
            model.addAttribute("eventos", List.of());
            model.addAttribute("salas", List.of());
            model.addAttribute("error", "Error al conectar con el API: " + e.getMessage());
        }
        return "eventos/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("evento", new EventoRequestDTO());
        model.addAttribute("salas", salaService.listarActivas());
        model.addAttribute("clientes", clienteService.listar());
        return "eventos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute EventoRequestDTO dto,
                          RedirectAttributes ra) {
        try {
            eventoService.crear(dto);
            ra.addFlashAttribute("mensaje", "Evento creado correctamente");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/eventos/nuevo";
        }
        return "redirect:/eventos";
    }

    @GetMapping("/cancelar/{id}")
    public String cancelar(@PathVariable int id, RedirectAttributes ra) {
        try {
            eventoService.cancelar(id);
            ra.addFlashAttribute("mensaje", "Evento cancelado correctamente");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/eventos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id, RedirectAttributes ra) {
        try {
            eventoService.eliminar(id);
            ra.addFlashAttribute("mensaje", "Evento eliminado correctamente");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/eventos";
    }
}