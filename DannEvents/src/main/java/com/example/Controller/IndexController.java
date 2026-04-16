package com.example.Controller;

import com.example.service.EventosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @Autowired
    private EventosService eventosService;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("eventos", eventosService.getEventosActivos());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
