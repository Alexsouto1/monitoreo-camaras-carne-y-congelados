#  Sistema de Monitoreo de Cámaras de carne y congelados

Este proyecto es una aplicación completa para monitorear el estado de cámaras, registrar lecturas de temperatura y humedad, y enviar alertas automáticas por correo electrónico.


# 📸 Sistema de Monitoreo de Cámaras (IoT)

![Vista previa del panel](./previsualizacion.png)

##  Tecnologías utilizadas
- **Backend:** Java 21, Spring Boot 4, Spring Security, Hibernate.
- **Frontend:** React + Vite, Tailwind CSS.
- **Base de Datos:** MySQL 8.0.
- **Infraestructura:** Docker & Docker Compose.

##  Cómo ejecutar el proyecto

### Requisitos previos
- Tener instalado [Docker Desktop](https://www.docker.com/products/docker-desktop/).

### Pasos para el despliegue
1. **Configurar variables de entorno:**
   Crea un archivo `.env` en la raíz con tus credenciales:
   ```text
   GMAIL_USER=tu-correo@gmail.com
   GMAIL_PASS=tu-contraseña-de-aplicacion