package org.example.gymfit.model;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SociosTsv {
    // Carpeta del usuario: se puede escribir aunque la app esté en Program Files
    private static final Path CARPETA = Paths.get(System.getProperty("user.home"), "GymFit");
    private static final Path RUTA = CARPETA.resolve("socios_gymfit.tsv");

    /**
     * Carga los socios del archivo TSV.
     * Si el archivo no existe, devuelve los datos de ejemplo.
     */
    public static List<Socio> cargar() {
        if (!Files.exists(RUTA)) {
            return new ArrayList<>(DatosEjemplo.cargarIniciales());
        }

        List<Socio> socios = new ArrayList<>();
        try {
            for (String linea : Files.readAllLines(RUTA)) {
                if (linea.isBlank()) continue;
                Socio socio = parsear(linea);
                if (socio != null) socios.add(socio);
            }
        } catch (IOException e) {
            System.err.println("No se pudo leer " + RUTA + ": " + e.getMessage());
        }
        return socios;
    }

    /** Guarda todos los socios en el archivo TSV, sobrescribiéndolo. */
    public static void guardar(List<Socio> socios) {
        try {
            Files.createDirectories(CARPETA);
            List<String> lineas = socios.stream()
                    .map(s -> String.join("\t",
                            nulo(s.getNombre()),
                            apellidos(s),
                            s.getFechaNacimiento() != null ? s.getFechaNacimiento().toString() : "",
                            s.getSexo() != null ? s.getSexo().name() : "",
                            nulo(s.getProvincia()),
                            s.getCuota() != null ? s.getCuota().name() : "",
                            nulo(s.getClases()),
                            nulo(s.getIban())))
                    .collect(Collectors.toList());
            Files.write(RUTA, lineas);
        } catch (IOException e) {
            System.err.println("No se pudo guardar " + RUTA + ": " + e.getMessage());
        }
    }

    private static Socio parsear(String linea) {
        // -1 mantiene las columnas vacías al final de la línea
        String[] c = linea.split("\t", -1);
        if (c.length < 8) {
            System.err.println("Línea ignorada (formato incorrecto): " + linea);
            return null;
        }
        try {
            return new Socio(
                    c[0],                                                  // nombre
                    c[1],                                                  // apellidos
                    c[2].isEmpty() ? null : LocalDate.parse(c[2]),         // fecha de nacimiento
                    c[3].isEmpty() ? null : Sexo.valueOf(c[3]),            // sexo
                    c[4],                                                  // provincia
                    c[5].isEmpty() ? null : Cuota.valueOf(c[5]),           // cuota
                    c[6],                                                  // clase principal
                    c[7]                                                   // IBAN
            );
        } catch (RuntimeException e) {
            System.err.println("Línea ignorada (datos no válidos): " + linea);
            return null;
        }
    }

    private static String apellidos(Socio s) {
        return (nulo(s.getApellido1()) + " " + nulo(s.getApellido2())).trim();
    }

    private static String nulo(String texto) {
        return texto != null ? texto : "";
    }
}
