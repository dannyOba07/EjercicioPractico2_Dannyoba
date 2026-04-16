package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class AvisosService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    public void enviarCorreoBienvenida(String destino, String nombre) {
        if (mailSender == null || destino == null || destino.trim().isEmpty()) {
            return;
        }
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destino);
            mensaje.setSubject("Bienvenido a DannEvents");
            mensaje.setText("Hola " + nombre + ", tu usuario fue creado correctamente en DannEvents.");
            mailSender.send(mensaje);
        } catch (Exception e) {
            System.out.println("No se pudo enviar el correo: " + e.getMessage());
        }
    }
}
