package com.example.service;

import com.example.Repository.UsuarioRepository;
import com.example.domain.Usuario;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AvisosService avisosService;

    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario getUsuario(Usuario usuario) {
        return usuarioRepository.findById(usuario.getId()).orElse(null);
    }

    public void save(Usuario usuario) {
        boolean esNuevo = (usuario.getId() == null);
        if (esNuevo || !usuario.getPassword().startsWith("$2a$")) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        usuarioRepository.save(usuario);
        if (esNuevo) {
            avisosService.enviarCorreoBienvenida(usuario.getEmail(), usuario.getNombre());
        }
    }

    public void registrar(Usuario usuario) {
        usuario.setActivo(true);
        save(usuario);
    }

    public void delete(Usuario usuario) {
        usuarioRepository.delete(usuario);
    }

    public boolean existeCorreo(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    public List<Usuario> getUsuariosPorRol(String rol) {
        return usuarioRepository.findByRolNombre(rol);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email);
        if (usuario == null) {
            throw new UsernameNotFoundException(email);
        }

        List<GrantedAuthority> permisos = new ArrayList<GrantedAuthority>();
        permisos.add(new SimpleGrantedAuthority("ROLE_" + usuario.getRol().getNombre()));

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                usuario.isActivo(),
                true,
                true,
                true,
                permisos
        );
    }
}