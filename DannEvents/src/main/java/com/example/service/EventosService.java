package com.example.service;

import com.example.Repository.EventosRepository;
import com.example.domain.Eventos;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventosService {

    @Autowired
    private EventosRepository eventosRepository;

    public List<Eventos> getEventos() {
        return eventosRepository.findAll();
    }

    public List<Eventos> getEventosActivos() {
        return eventosRepository.findByActivo(true);
    }

    public Eventos getEvento(Eventos evento) {
        return eventosRepository.findById(evento.getId()).orElse(null);
    }

    public void save(Eventos evento) {
        eventosRepository.save(evento);
    }

    public void delete(Eventos evento) {
        eventosRepository.delete(evento);
    }

    public List<Eventos> consultarPorEstado(boolean activo) {
        return eventosRepository.findByActivo(activo);
    }

    public List<Eventos> consultarPorFechas(LocalDate inicio, LocalDate fin) {
        return eventosRepository.findByFechaBetween(inicio, fin);
    }

    public List<Eventos> consultarPorNombre(String nombre) {
        return eventosRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public long contarActivos() {
        return eventosRepository.countByActivoTrue();
    }
}