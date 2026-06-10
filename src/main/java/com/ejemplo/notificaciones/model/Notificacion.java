package com.ejemplo.notificaciones.model;

public interface Notificacion {
    void enviar(String destinatario, String mensaje);
    String getTipo();
}
