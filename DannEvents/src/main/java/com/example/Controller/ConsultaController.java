package com.example.Controller;

import com.example.service.EventosService;
import com.example.service.UsuarioService;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConsultaController {

    @Autowired
    private EventosService eventosService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/consultas/listado")
    public String listado(Model model) {
        model.addAttribute("totalActivos", eventosService.contarActivos());
        return "consultas/listado";
    }

    @PostMapping("/consultas/estado")
    public String porEstado(@RequestParam boolean activo, Model model) {
        model.addAttribute("tituloConsulta", "Eventos por estado");
        model.addAttribute("eventosResultado", eventosService.consultarPorEstado(activo));
        model.addAttribute("totalActivos", eventosService.contarActivos());
        return "consultas/listado";
    }

    @PostMapping("/consultas/fechas")
    public String porFechas(@RequestParam String fechaInicio, @RequestParam String fechaFin, Model model) {
        model.addAttribute("tituloConsulta", "Eventos por rango de fechas");
        model.addAttribute("eventosResultado", eventosService.consultarPorFechas(LocalDate.parse(fechaInicio), LocalDate.parse(fechaFin)));
        model.addAttribute("totalActivos", eventosService.contarActivos());
        return "consultas/listado";
    }

    @PostMapping("/consultas/nombre")
    public String porNombre(@RequestParam String nombre, Model model) {
        model.addAttribute("tituloConsulta", "Eventos por nombre");
        model.addAttribute("eventosResultado", eventosService.consultarPorNombre(nombre));
        model.addAttribute("totalActivos", eventosService.contarActivos());
        return "consultas/listado";
    }

    @PostMapping("/consultas/rol")
    public String porRol(@RequestParam String rol, Model model) {
        model.addAttribute("tituloConsultaUsuarios", "Usuarios por rol");
        model.addAttribute("usuariosResultado", usuarioService.getUsuariosPorRol(rol));
        model.addAttribute("totalActivos", eventosService.contarActivos());
        return "consultas/listado";
    }
}
