package com.ejemplo.notificaciones.model;

public class NotificacionSMS implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[SMS] Para: " + destinatario + " | Mensaje: " + mensaje);
    }

    @Override
    public String getTipo() {
        return "SMS";
    }
}
