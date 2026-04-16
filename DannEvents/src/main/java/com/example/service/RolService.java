package com.example.service;

import com.example.Repository.RolRepository;
import com.example.domain.Rol;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }

    public Rol getRol(Rol rol) {
        return rolRepository.findById(rol.getId()).orElse(null);
    }

    public void save(Rol rol) {
        rolRepository.save(rol);
    }

    public void delete(Rol rol) {
        rolRepository.delete(rol);
    }
}