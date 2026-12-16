# GymFit Manager

 Antonio Gómez Garcerán

El Keystore Guarda las claves privadas,dentro hay una o varias claves, y todo el conjunto está protegido por una contraseña.

El alias es el nombre con el que se identifica cada clave dentro del keystore. Un mismo keystore puede contener varias claves, cada una con su alias,
y el alias es lo que le dice a jarsigner cuál usar.

El .sf tiene en el manifiesto las huellas de las entradas del manifiesto
.RSA: contiene la firma y el certificado. 

## Descargas

Los instaladores 

| Sistema | Archivo |
|---|---|
| Windows | GymFitManager-1.0-Setup.exe |
| Windows (sin instalar) | GymFit.exe |
| Linux (Debian/Ubuntu) | gymfit-manager_1.0-1_amd64.deb |
| Cualquiera con Java 21 | gymfit.jar |

## Requisitos

- Java 21 o superior instalado, salvo que el instalador incluya el JRE.

## Instalación en Windows

1. Descarga `GymFitManager-1.0-Setup.exe`.
2. Ejecútalo. Si aparece el aviso de SmartScreen, pulsa **Más información → Ejecutar de todas formas**. El aviso aparece porque el certificado es autofirmado.
3. Acepta la licencia y elige la carpeta de instalación (por defecto, `Program Files`).
4. Pulsa **Instalar** y espera a que termine el progreso.
5. Abre GymFit Manager desde el menú Inicio.

## Instalación en Linux

```bash
sudo dpkg -i gymfit-manager_1.0-1_amd64.deb
sudo apt-get -f install   # solo si faltan dependencias
```

## Desinstalación

| Sistema | Acción | Cómo |
|---|---|---|
| Windows | Desinstalar | **Configuración → Aplicaciones → GymFit Manager → Desinstalar** |
| Linux | Desinstalar | `sudo apt-get remove gymfit-manager` |
| Linux | Limpiar caché | `sudo apt-get clean` (borra paquetes descargados; no desinstala la aplicación) |
| Linux | Purgar | `sudo apt-get purge gymfit-manager` (elimina también la configuración del sistema) |

## Datos de la aplicación

Los socios se guardan en `socios_gymfit.tsv`, en la carpeta del usuario:

- Windows: `C:\Users\USUARIO\GymFit\`
- Linux: `~/GymFit/`

Desinstalar la aplicación no borra estos datos. Para eliminarlos, borra esa carpeta a mano.

## Firma digital

El JAR se firma con `jarsigner` usando un keystore propio:

- **Keystore:** archivo que guarda la clave privada y el certificado. Se crea con `keytool`. No se incluye en el repositorio.
- **Alias:** nombre con el que se identifica la clave dentro del keystore (`gymfit`).
- **Ficheros de firma dentro del JAR:**
    - `META-INF/MANIFEST.MF`: huellas de todos los archivos.
    - `.SF`: huellas de las entradas del manifiesto.
    - `.RSA` (o `.DSA` con clave DSA): firma y certificado.

Comandos usados:

```bash
keytool -genkeypair -alias gymfit -keyalg RSA -keysize 2048 -validity 730 -keystore gymfit.keystore
jarsigner -keystore gymfit.keystore target/gymfit.jar gymfit
jarsigner -verify -verbose -certs target/gymfit.jar
```

Las contraseñas no se incluyen en este repositorio.

El certificado es autofirmado, así que Windows y Java mostrarán avisos de confianza. Para una distribución real haría falta un certificado emitido por una autoridad certificadora.

## Compilar desde el código

```bash
./mvnw clean package
```

En Windows, usa `mvnw.cmd clean package`. El resultado es `target/gymfit.jar`.

## Capturas

![Pantalla principal](capturas/principal.png)
![Instalador](capturas/instalador.png)
![Desinstalación](capturas/desinstalacion.png)