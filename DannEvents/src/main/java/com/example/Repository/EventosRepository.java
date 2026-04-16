package com.example.Repository;

import com.example.domain.Eventos;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventosRepository extends JpaRepository<Eventos, Integer> {

    public List<Eventos> findByActivo(boolean activo);

    public List<Eventos> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    public List<Eventos> findByNombreContainingIgnoreCase(String nombre);

    public long countByActivoTrue();
}
