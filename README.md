# 🔔 API REST de Notificaciones — Patrón Factory Method

> **Actividad Práctica:** Implementación del Patrón Factory Method en Spring Boot

---

## 📐 Arquitectura del Proyecto

```
notificaciones/
├── pom.xml
└── src/main/java/com/ejemplo/notificaciones/
    ├── NotificacionesApplication.java       ← Punto de entrada Spring Boot
    ├── model/
    │   ├── Notificacion.java                ← Producto (Interfaz)
    │   ├── NotificacionEmail.java           ← Producto Concreto
    │   ├── NotificacionSMS.java             ← Producto Concreto
    │   ├── NotificacionWhatsApp.java        ← Producto Concreto
    │   └── NotificacionResponse.java        ← DTO de respuesta
    ├── factory/
    │   └── NotificacionFactory.java         ← LA FÁBRICA (centralizador)
    ├── service/
    │   └── NotificacionService.java         ← Lógica de negocio
    └── controller/
        └── NotificacionController.java      ← Endpoints REST
```

---

## 🚀 Endpoints disponibles

| Método | URL | Parámetros |
|--------|-----|------------|
| GET | `/notificaciones/email` | `destinatario`, `mensaje` |
| GET | `/notificaciones/sms` | `destinatario`, `mensaje` |
| GET | `/notificaciones/whatsapp` | `destinatario`, `mensaje` |
| GET | `/notificaciones/enviar` | `tipo`, `destinatario`, `mensaje` |

### Ejemplos de uso (curl)
```bash
curl "http://localhost:8080/notificaciones/email?destinatario=ana@mail.com&mensaje=Hola"
curl "http://localhost:8080/notificaciones/sms?destinatario=%2B573001234567&mensaje=Tu+codigo+es+1234"
curl "http://localhost:8080/notificaciones/whatsapp?destinatario=%2B573009876543&mensaje=Bienvenido"
# Genérico:
curl "http://localhost:8080/notificaciones/enviar?tipo=sms&destinatario=%2B57300&mensaje=Test"
```

### Respuesta JSON ejemplo
```json
{
  "tipo": "EMAIL",
  "destinatario": "ana@mail.com",
  "mensaje": "Hola",
  "estado": "ENVIADO"
}
```

---

## ▶️ Cómo ejecutar

```bash
# Requisitos: Java 17+ y Maven 3.8+
cd notificaciones
mvn spring-boot:run
```

---

## 💡 Diagrama del Patrón Factory Method

```
┌─────────────────────────────────────────────────────────┐
│                   CLIENTE (Controller)                  │
│   NO usa "new" — sólo llama al Service                  │
└─────────────────────────┬───────────────────────────────┘
                          │ delega
                          ▼
┌─────────────────────────────────────────────────────────┐
│                   Service                               │
│   Trabaja con la interfaz Notificacion                  │
│   NO sabe qué implementación concreta se usará          │
└─────────────────────────┬───────────────────────────────┘
                          │ crearNotificacion(tipo)
                          ▼
┌─────────────────────────────────────────────────────────┐
│             NotificacionFactory  ← LA FÁBRICA           │
│   Centraliza TODO el "new"                              │
│   "email"     → new NotificacionEmail()                 │
│   "sms"       → new NotificacionSMS()                   │
│   "whatsapp"  → new NotificacionWhatsApp()              │
└─────────────────────────────────────────────────────────┘
                          │
           ┌──────────────┼──────────────┐
           ▼              ▼              ▼
   ┌──────────────┐ ┌──────────┐ ┌─────────────────┐
   │Notificacion  │ │Notificac │ │NotificacionWhat │
   │Email         │ │ionSMS    │ │sApp             │
   │implements    │ │implements│ │implements       │
   │Notificacion  │ │Notific.  │ │Notificacion     │
   └──────────────┘ └──────────┘ └─────────────────┘
```

---

## 📝 Evaluación y Reflexión — Respuestas

### 1. ¿Por qué se considera un anti-patrón usar `new` directamente en todas las clases?

Usar `new TipoConcreto()` disperso en controladores y servicios genera **acoplamiento rígido**: el código
que llama conoce la clase exacta que necesita instanciar. Esto viola el **Principio de Inversión de
Dependencias** (la D de SOLID) porque los módulos de alto nivel (Controller, Service) dependen
directamente de módulos de bajo nivel (implementaciones concretas) en lugar de depender de abstracciones.

Las consecuencias prácticas son:
- **Difícil de cambiar:** para añadir un canal (ej. Telegram) hay que buscar y modificar todos los
  lugares del código que hacen `new Notificacion...()`.
- **Difícil de probar:** no se pueden inyectar mocks o stubs sin cambiar el código de producción.
- **Violación de la responsabilidad única:** el Controller o Service asume también la responsabilidad
  de decidir qué objeto construir.

La fábrica centraliza esa decisión en un único punto, eliminando el acoplamiento.

---

### 2. ¿Cuál es la diferencia estructural entre el Producto (Interfaz) y los Productos Concretos?

| | Producto — `Notificacion` (Interfaz) | Producto Concreto — ej. `NotificacionEmail` |
|---|---|---|
| **Qué define** | El **contrato**: qué métodos existen (`enviar`, `getTipo`) | La **implementación real** de esos métodos |
| **Qué sabe** | Nada sobre canales específicos | Todo sobre su canal (SMTP, Twilio, API WhatsApp…) |
| **Quién la conoce** | Service, Controller, Factory | Sólo la Factory (que la crea) |
| **Puede cambiar** | Rara vez; romper la interfaz afecta todo | Frecuentemente, sin impactar al resto |
| **Rol en SOLID** | Abstracción → Principio Abierto/Cerrado | Extensión → se añaden nuevos sin modificar los existentes |

La interfaz actúa como "lenguaje común" entre la fábrica y los consumidores. Los productos concretos
son los "dialectos" que hablan ese lenguaje cada uno a su manera.

---

### 3. En una arquitectura Spring Boot, ¿qué rol asume la Fábrica frente al Controller y al Service?

```
Controller  →  recibe la petición HTTP y valida parámetros de entrada
Service     →  orquesta la lógica de negocio (¿qué hacer?)
Factory     →  decide y construye el objeto correcto (¿con qué?)
```

- El **Controller** conoce las URLs, parámetros HTTP y códigos de respuesta; NO sabe nada sobre
  canales de notificación.
- El **Service** sabe que hay que enviar una notificación y procesar el resultado; NO sabe cuál de
  las implementaciones concretas se usará.
- La **Fábrica** es el único lugar del sistema que conoce todas las clases concretas. Está anotada
  con `@Component` para que Spring la gestione y pueda inyectarse en el Service.

Esta separación respeta la **Responsabilidad Única**: cada capa tiene una razón de cambio distinta.

---

### 4. ¿Cómo garantiza este patrón la escalabilidad frente a nuevos requerimientos funcionales?

El patrón garantiza escalabilidad mediante el **Principio Abierto/Cerrado (OCP)**:

> *"El software debe estar abierto para extensión, pero cerrado para modificación."*

Para añadir un nuevo canal (ej. Telegram), los pasos son:

1. Crear `NotificacionTelegram implements Notificacion` → **extensión** (nueva clase).
2. Añadir `case "telegram" -> new NotificacionTelegram()` en la Factory → **un solo punto de cambio**.
3. Añadir `@GetMapping("/telegram")` en el Controller si se requiere endpoint dedicado → **opcional**.

El Service, los otros productos concretos y la interfaz **no se tocan**. Esto significa que el
sistema puede crecer en capacidades sin riesgo de romper la funcionalidad existente, lo que es
exactamente la definición de escalabilidad arquitectónica.
