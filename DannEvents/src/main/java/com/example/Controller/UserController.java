package com.example.Controller;

import com.example.domain.Usuario;
import com.example.service.RolService;
import com.example.service.UsuarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolService rolService;

    @GetMapping("/usuario/listado")
    public String listado(Model model) {
        List<Usuario> usuarios = usuarioService.getUsuarios();
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("totalUsuarios", usuarios.size());
        return "usuario/listado";
    }

    @GetMapping("/usuario/nuevo")
    public String nuevo(Usuario usuario, Model model) {
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/modifica";
    }

    @PostMapping("/usuario/guardar")
    public String guardar(Usuario usuario) {
        usuarioService.save(usuario);
        return "redirect:/usuario/listado";
    }

    @GetMapping("/usuario/modificar/{id}")
    public String modificar(Usuario usuario, Model model) {
        model.addAttribute("usuario", usuarioService.getUsuario(usuario));
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/modifica";
    }

    @GetMapping("/usuario/eliminar/{id}")
    public String eliminar(Usuario usuario) {
        usuarioService.delete(usuario);
        return "redirect:/usuario/listado";
    }

    @GetMapping("/usuario/detalle/{id}")
    public String detalle(Usuario usuario, Model model) {
        model.addAttribute("usuario", usuarioService.getUsuario(usuario));
        return "usuario/detalle";
    }

    @GetMapping("/usuario/registro")
    public String registro(Usuario usuario, Model model) {
        model.addAttribute("roles", rolService.getRoles());
        return "usuario/registro";
    }

    @PostMapping("/usuario/guardarRegistro")
    public String guardarRegistro(Usuario usuario, Model model) {
        if (usuarioService.existeCorreo(usuario.getEmail())) {
            model.addAttribute("roles", rolService.getRoles());
            model.addAttribute("mensaje", "El correo ya existe en el sistema.");
            return "usuario/registro";
        }
        usuarioService.registrar(usuario);
        return "redirect:/login?registro";
    }
}