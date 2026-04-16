package com.example.Repository;

import com.example.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Integer> {

    public Rol findByNombre(String nombre);
}
