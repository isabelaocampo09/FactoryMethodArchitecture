package com.ejemplo.notificaciones.model;

public class NotificacionWhatsApp implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[WHATSAPP] Para: " + destinatario + " | Mensaje: " + mensaje);
    }

    @Override
    public String getTipo() {
        return "WHATSAPP";
    }
}
