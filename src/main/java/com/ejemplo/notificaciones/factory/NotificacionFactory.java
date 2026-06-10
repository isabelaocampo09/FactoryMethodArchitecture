package com.ejemplo.notificaciones.factory;

import com.ejemplo.notificaciones.model.Notificacion;
import com.ejemplo.notificaciones.model.NotificacionEmail;
import com.ejemplo.notificaciones.model.NotificacionSMS;
import com.ejemplo.notificaciones.model.NotificacionWhatsApp;
import org.springframework.stereotype.Component;

@Component
public class NotificacionFactory {

    /**
     * @param tipo  "email", "sms" o "whatsapp" (insensible a mayúsculas)
     * @return      
     * @throws IllegalArgumentException
     */
    public Notificacion crearNotificacion(String tipo) {
        return switch (tipo.toLowerCase().trim()) {
            case "email"     -> new NotificacionEmail();
            case "sms"       -> new NotificacionSMS();
            case "whatsapp"  -> new NotificacionWhatsApp();
            default          -> throw new IllegalArgumentException(
                    "Tipo de notificación no soportado: " + tipo +
                    ". Tipos válidos: email, sms, whatsapp");
        };
    }
}
