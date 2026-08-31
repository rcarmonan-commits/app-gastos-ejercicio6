# Aplicación Web: Gestión de Gastos (Ejercicio 6)

Este proyecto es una aplicación web desarrollada en **Java Servlet y JSP** como parte de la Actividad Académica "Servlets/JSP: introducción a la segunda generación del desarrollo de aplicaciones web".

## 1. Requisitos y Tecnologías
La aplicación cumple con los lineamientos establecidos:
- **Tecnología Principal:** Java Servlet y JSP puro. No se utilizan frameworks prohibidos como Spring, Hibernate o JSF.
- **Arquitectura:** Sigue el patrón **Modelo-Vista-Controlador (MVC)** separando la lógica en Servlets (Controladores), POJOs y DAOs (Modelo) y JSPs (Vistas).
- **Entidades:** Gestiona dos entidades principales con CRUD completo: `Usuario` y `Gasto` (Ejercicio 6).
- **Diseño Web:** Uso de CSS nativo.

## 2. Base de Datos
El proyecto utiliza una base de datos relacional (MySQL).

- **Script SQL:** El archivo de creación de las tablas e inserción de datos iniciales se encuentra en la ruta: `src/main/webapp/schema.sql`.
- **Datos iniciales:** El script inserta automáticamente el usuario administrador por defecto (`admin` / `admin123`).

## 3. Variables Necesarias y Configuración
El sistema está diseñado para ser dinámico y seguro. **No hay contraseñas de base de datos quemadas en el código.**

Para configurar las variables de la base de datos y del servidor de correos SMTP, la aplicación cuenta con un **Instalador Web**.
1. Al acceder a la aplicación por primera vez (o si no encuentra las credenciales), se redirigirá automáticamente a la página de instalación (`instalador.jsp`).
2. Allí deberá ingresar: URL de conexión, Usuario de BD y Clave de BD.
3. Esta información se guardará localmente en el servidor.
4. Las credenciales para el servicio de recuperación por correo (SMTP) se pueden configurar posteriormente iniciando sesión como Administrador.

## 4. Instrucciones para ejecutar la aplicación (Local)
1. Clonar el repositorio usando Git.
2. Contar con Java 17, Apache Maven y Apache Tomcat 9.
3. Compilar el proyecto ejecutando: `mvn clean package`
4. Tomar el archivo generado `app-gastos-ejercicio6-1.0-SNAPSHOT.war` de la carpeta `/target` y colocarlo en la carpeta `webapps` de Tomcat.
5. Iniciar Tomcat. Al navegar a `http://localhost:8080/app-gastos-ejercicio6`, el sistema le guiará por la instalación de la Base de Datos.

## 5. Datos de Entrega

* **Estudiante:** [PON_AQUI_TU_NOMBRE_COMPLETO_Y_CODIGO]
* **Ejercicio Asignado:** Número 6 - Gasto
* **Código Fuente (GitHub):** [PON_AQUI_LA_URL_DE_TU_REPOSITORIO]
* **Video de Sustentación (YouTube/Vimeo):** [PON_AQUI_LA_URL_DE_TU_VIDEO]
* **Aplicación Desplegada (Alwaysdata):** [PON_AQUI_LA_URL_DE_TU_APLICACION_EN_INTERNET]

## 6. Historial de Cambios / Correcciones

* **Agosto 2026:** Se corrigió un error en el módulo de usuarios donde la búsqueda no funcionaba porque el `ServletUsuario` ignoraba el parámetro de búsqueda. También se corrigió la funcionalidad del botón limpiar y se mostraron los mensajes correspondientes al usuario.

---
*Desarrollado para la Unidad 1 - Desarrollo Web.*
