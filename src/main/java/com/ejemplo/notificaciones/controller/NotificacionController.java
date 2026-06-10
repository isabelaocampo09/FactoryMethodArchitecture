package com.ejemplo.notificaciones.controller;

import com.ejemplo.notificaciones.model.NotificacionResponse;
import com.ejemplo.notificaciones.service.NotificacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping("/email")
    public ResponseEntity<NotificacionResponse> enviarEmail(
            @RequestParam String destinatario,
            @RequestParam String mensaje) {

        NotificacionResponse response =
                service.procesarNotificacion("email", destinatario, mensaje);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sms")
    public ResponseEntity<NotificacionResponse> enviarSms(
            @RequestParam String destinatario,
            @RequestParam String mensaje) {

        NotificacionResponse response =
                service.procesarNotificacion("sms", destinatario, mensaje);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/whatsapp")
    public ResponseEntity<NotificacionResponse> enviarWhatsApp(
            @RequestParam String destinatario,
            @RequestParam String mensaje) {

        NotificacionResponse response =
                service.procesarNotificacion("whatsapp", destinatario, mensaje);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/enviar")
    public ResponseEntity<?> enviarGenerico(
            @RequestParam String tipo,
            @RequestParam String destinatario,
            @RequestParam String mensaje) {

        try {
            NotificacionResponse response =
                    service.procesarNotificacion(tipo, destinatario, mensaje);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
