package com.example.Controller;

import com.example.domain.Eventos;
import com.example.service.EventosService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EventosController {

    @Autowired
    private EventosService eventosService;

    @GetMapping("/eventos/listado")
    public String listado(Model model) {
        List<Eventos> eventos = eventosService.getEventos();
        model.addAttribute("eventos", eventos);
        model.addAttribute("totalEventos", eventos.size());
        return "eventos/listado";
    }

    @GetMapping("/eventos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("evento", new Eventos());
        return "eventos/modifica";
    }

    @PostMapping("/eventos/guardar")
    public String guardar(Eventos evento) {
        eventosService.save(evento);
        return "redirect:/eventos/listado";
    }

    @GetMapping("/eventos/modificar/{id}")
    public String modificar(Eventos evento, Model model) {
        model.addAttribute("evento", eventosService.getEvento(evento));
        return "eventos/modifica";
    }

    @GetMapping("/eventos/eliminar/{id}")
    public String eliminar(Eventos evento) {
        eventosService.delete(evento);
        return "redirect:/eventos/listado";
    }

    @GetMapping("/eventos/detalle/{id}")
    public String detalle(Eventos evento, Model model) {
        model.addAttribute("evento", eventosService.getEvento(evento));
        return "eventos/detalle";
    }

    @GetMapping("/eventos/ver/{id}")
    public String verPublico(Eventos evento, Model model) {
        model.addAttribute("evento", eventosService.getEvento(evento));
        return "eventos/detalle";
    }
}
