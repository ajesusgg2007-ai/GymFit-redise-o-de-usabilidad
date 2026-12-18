# GymFit Manager

Aplicación de escritorio para la gestión de socios de un gimnasio, desarrollada con JavaFX.

**Versión:** 1.0
**Autor/a:** Antonio Gómez Garcerán
**Módulo:** Desarrollo de Interfaces · 2.º DAM

## Descargas

Los instaladores están en la [última release](https://github.com/USUARIO/GymFit-redise-o-de-usabilidad/releases/latest):

| Archivo | Descripción |
|---|---|
| `GymFitManager-1.0-Setup.exe` | Instalador de Windows con asistente (recomendado) |
| `GymFit.exe` | Ejecutable de Windows, sin instalación |
| `gymfit.jar` | JAR ejecutable, para cualquier sistema con Java 21 |

## Requisitos

- Windows 10 u 11.
- Java 21 o superior, salvo que uses el instalador, que no lo incluye.

## Instalación en Windows

1. Descarga `GymFitManager-1.0-Setup.exe`.
2. Ejecútalo. Si aparece el aviso de SmartScreen, pulsa **Más información → Ejecutar de todas formas**. El aviso aparece porque el certificado es autofirmado.
3. Acepta la licencia.
4. Elige la carpeta de instalación. Por defecto es `Program Files\GymFit Manager`.
5. Pulsa **Instalar** y espera a que termine.
6. Abre GymFit Manager desde el menú Inicio.

## Desinstalación en Windows

1. Ve a **Configuración → Aplicaciones**.
2. Busca **GymFit Manager** y pulsa **Desinstalar**.

## Datos de la aplicación

Los socios se guardan en `socios_gymfit.tsv`, en la carpeta del usuario:

- Windows: `C:\Users\USUARIO\GymFit\`

Desinstalar la aplicación no borra estos datos. Para eliminarlos, borra esa carpeta a mano.

## Compilar desde el código

Requisitos: JDK 21 y Maven (o el wrapper incluido).

```powershell
.\mvnw.cmd clean package
```

El JAR resultante queda en `target\gymfit.jar`.

## Firma digital

El JAR se firma con `jarsigner` usando un keystore propio:

- **Keystore:** archivo que guarda la clave privada y el certificado. Se crea con `keytool`. No se incluye en el repositorio.
- **Alias:** nombre con el que se identifica la clave dentro del keystore (`gymfit`).
- **Ficheros de firma dentro del JAR:**
  - `META-INF/MANIFEST.MF`: huellas de todos los archivos.
  - `.SF`: huellas de las entradas del manifiesto.
  - `.RSA`: firma y certificado. Se llama así porque la clave es RSA; con una clave DSA sería `.DSA`.

```powershell
keytool -genkeypair -alias gymfit -keyalg RSA -keysize 2048 -validity 730 -keystore gymfit.keystore
jarsigner -keystore gymfit.keystore target\gymfit.jar gymfit
jarsigner -verify -verbose -certs target\gymfit.jar
```

Las contraseñas no se incluyen en este repositorio.

El certificado es autofirmado, así que Java y Windows mostrarán avisos de confianza. En una distribución real haría falta un certificado emitido por una autoridad certificadora.

## Empaquetado

- **Ejecutable:** Launch4j, con la configuración en `launch4j-gymfit.xml`. El JAR va incluido dentro del `.exe`.
- **Instalador:** Inno Setup, con el script `GymFit.iss` y la licencia `licencia.txt`.

## Capturas

![asistente.png](img_1.png)
![ejecución.png](img.png)
![desisntalacion.png](img_2.png)

 ## Enlace repositorio

https://github.com/ajesusgg2007-ai/GymFit-redise-o-de-usabilidad/releases/tag/v1.0