package com.example.Repository;

import com.example.domain.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    public Usuario findByEmail(String email);

    public boolean existsByEmail(String email);

    public List<Usuario> findByRolNombre(String nombre);
}
