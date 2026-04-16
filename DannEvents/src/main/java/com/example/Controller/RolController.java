package com.example.Controller;

import com.example.domain.Rol;
import com.example.service.RolService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping("/rol/listado")
    public String listado(Model model) {
        List<Rol> roles = rolService.getRoles();
        model.addAttribute("roles", roles);
        model.addAttribute("totalRoles", roles.size());
        return "rol/listado";
    }

    @GetMapping("/rol/nuevo")
    public String nuevo(Rol rol) {
        return "rol/modifica";
    }

    @PostMapping("/rol/guardar")
    public String guardar(Rol rol) {
        rolService.save(rol);
        return "redirect:/rol/listado";
    }

    @GetMapping("/rol/modificar/{id}")
    public String modificar(Rol rol, Model model) {
        model.addAttribute("rol", rolService.getRol(rol));
        return "rol/modifica";
    }

    @GetMapping("/rol/eliminar/{id}")
    public String eliminar(Rol rol) {
        rolService.delete(rol);
        return "redirect:/rol/listado";
    }
}