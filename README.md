# Gestor de Pensum - Aplicación Web con Servlets

Esta es una aplicación web Java con Servlets para gestionar estudiantes (Gestor de Pensum), desarrollada como evidencia **GA7-220501096-AA2-EV02**.

## Tecnologías
- **Java 8+**
- **Servlet API 4.0.1**
- **JSP / JSTL**
- **SQLite** (Base de datos embebida)
- **Maven** (Gestión de dependencias)

## Ejecución Automática (Recomendado)
Hemos incluido un script de PowerShell que descarga Maven y Tomcat, compila el proyecto y ejecuta el servidor automáticamente.

1.  Abre PowerShell en esta carpeta.
2.  Ejecuta el siguiente comando:
    ```powershell
    ./setup_and_run.ps1
    ```
3.  La primera vez tomará unos minutos descargando dependencias.
4.  Una vez iniciado, abre tu navegador en: `http://localhost:8081/pensum-manager`

## Solución de Problemas (Troubleshooting)

### Error 404 o "Address already in use"
Si al ejecutar el script te aparece un error de puerto ocupado o la página no carga (404), el script ahora incluye una limpieza automática, pero también puedes intentar:
1. Detener el script con `Ctrl + C`.
2. Esperar unos segundos.
3. Volver a ejecutar `./setup_and_run.ps1` (automáticamente matará procesos antiguos y limpiará instalaciones corruptas).


## Construcción Manual
Si prefieres hacerlo manualmente:
- Ejecuta `mvn package`
- Despliega el archivo `target/pensum-manager.war` en la carpeta `webapps` de tu Tomcat.

## Base de Datos
La aplicación utiliza **SQLite**. Un archivo de base de datos `pensum_manager.db` se creará automáticamente en el directorio raíz (donde se ejecute Tomcat) al iniciar la aplicación.
