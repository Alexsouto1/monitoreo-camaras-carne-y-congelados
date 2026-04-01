package com.alex.estadocamaras.services;

import com.alex.estadocamaras.models.Lectura;
import com.alex.estadocamaras.repositories.LecturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LecturaService {

    @Autowired
    private LecturaRepository repository;

    @Autowired
    private JavaMailSender emailSender;

    @Value("${GMAIL_USER}")
    private String emailDestino;

    public List<Lectura> obtenerTodas() {
        return repository.findAll();
    }

    public Lectura registrar(Lectura lectura) {
        Lectura guardada = repository.save(lectura);
        verificarAlerta(guardada);
        return guardada;
    }

    public void verificarAlerta(Lectura lectura) {
        if (lectura.getNombreCamara() == null) return;

        String nombre = lectura.getNombreCamara().toLowerCase();
        double temp = lectura.getTemperatura();
        double hum = lectura.getHumedad();

        boolean hayAnomalia = false;
        String motivo = "";

        // 1. VERIFICACIÓN DE TEMPERATURA
        if (nombre.contains("carne")) {
            if (temp > 4.0) {
                hayAnomalia = true;
                motivo = "TEMPERATURA ALTA EN CARNE";
            } else if (temp < 0.0) {
                hayAnomalia = true;
                motivo = "RIESGO DE CONGELACIÓN EN CARNE";
            }
        } else if (nombre.contains("congelado")) {
            if (temp > -15.0) {
                hayAnomalia = true;
                motivo = "RIESGO DE DESCONGELACIÓN";
            } else if (temp < -25.0) {
                hayAnomalia = true;
                motivo = "TEMPERATURA DEMASIADO BAJA (Gasto Innecesario)";
            }
        }

        // 2. VERIFICACIÓN DE HUMEDAD (Si no hubo alerta de temp, o para añadirla)
        // Usamos los umbrales: < 70% (Seco) o > 95% (Moho)
        if (hum < 70.0 || hum > 95.0) {
            String motivoHumedad = (hum < 70.0) ? "AIRE DEMASIADO SECO" : "HUMEDAD EXCESIVA (Riesgo Moho)";

            if (hayAnomalia) {
                motivo += " + " + motivoHumedad; // Si ya había alerta de temp, sumamos esta
            } else {
                hayAnomalia = true;
                motivo = motivoHumedad;
            }
        }

        if (hayAnomalia) {
            enviarEmailAlerta(lectura, motivo);
        }
    }

    private void enviarEmailAlerta(Lectura lectura, String motivo) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(emailDestino);
            message.setSubject("⚠️ ALERTA CRÍTICA: " + lectura.getNombreCamara());
            message.setText("Se ha detectado una anomalía técnica.\n\n" +
                    "DETALLE DEL ERROR: " + motivo + "\n" +
                    "CÁMARA: " + lectura.getNombreCamara() + "\n" +
                    "VALORES ACTUALES:\n" +
                    " - Temperatura: " + lectura.getTemperatura() + "°C\n" +
                    " - Humedad: " + lectura.getHumedad() + "% HR\n\n" +
                    "Fecha del registro: " + lectura.getFechaRegistro() + "\n" +
                    "Acción: Por favor, verifique el equipo de frío y los humidificadores.");

            emailSender.send(message);
            System.out.println("✅ Email enviado por: " + motivo);
        } catch (Exception e) {
            System.err.println("❌ Error enviando email: " + e.getMessage());
        }
    }
}