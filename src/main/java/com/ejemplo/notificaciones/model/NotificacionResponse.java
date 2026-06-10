package com.ejemplo.notificaciones.model;

public class NotificacionResponse {

    private String tipo;
    private String destinatario;
    private String mensaje;
    private String estado;

    public NotificacionResponse(String tipo, String destinatario,
                                String mensaje, String estado) {
        this.tipo        = tipo;
        this.destinatario = destinatario;
        this.mensaje     = mensaje;
        this.estado      = estado;
    }

    public String getTipo()          { return tipo; }
    public String getDestinatario()  { return destinatario; }
    public String getMensaje()       { return mensaje; }
    public String getEstado()        { return estado; }
}
