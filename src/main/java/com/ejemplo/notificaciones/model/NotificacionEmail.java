package com.ejemplo.notificaciones.model;

public class NotificacionEmail implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[EMAIL] Para: " + destinatario + " | Mensaje: " + mensaje);
        // Aquí iría la lógica real con JavaMailSender, etc.
    }

    @Override
    public String getTipo() {
        return "EMAIL";
    }
}
