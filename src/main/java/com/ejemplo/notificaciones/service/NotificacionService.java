package com.ejemplo.notificaciones.service;

import com.ejemplo.notificaciones.factory.NotificacionFactory;
import com.ejemplo.notificaciones.model.Notificacion;
import com.ejemplo.notificaciones.model.NotificacionResponse;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {

    private final NotificacionFactory factory;

    public NotificacionService(NotificacionFactory factory) {
        this.factory = factory;
    }

    public NotificacionResponse procesarNotificacion(String tipo,
                                                    String destinatario,
                                                    String mensaje) {
      
        Notificacion notificacion = factory.crearNotificacion(tipo);
        notificacion.enviar(destinatario, mensaje);

        return new NotificacionResponse(
                notificacion.getTipo(),
                destinatario,
                mensaje,
                "ENVIADO"
        );
    }
}
