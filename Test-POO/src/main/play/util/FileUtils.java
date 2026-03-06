package main.play.util;

import main.play.contenido.Contenido;
import main.play.contenido.Documental;
import main.play.contenido.Genero;
import main.play.contenido.Pelicula;
import main.play.excepcion.PeliculaExistenteException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static final String NOMBRE_ARCHIVO = "peliculas.txt";
    private static final String SEPARADOR = "|";

    /**
     * Escribe la información de una película en formato de texto.
     * Si la fecha de estreno es null, se usa la fecha actual como valor por defecto.
     *
     * @param contenido La película a escribir
     */
    public static void escribirContenido(Contenido contenido) {
        // Si la fecha de estreno es null, usar la fecha actual como valor por defecto
        String fechaEstrenoStr = contenido.getFechaEstreno() != null
                ? contenido.getFechaEstreno().toString()
                : LocalDate.now().toString();

        String linea = String.join(SEPARADOR,
                contenido.getTitulo(),
                String.valueOf(contenido.getDuracion()),
                contenido.getGenero().name(),
                String.valueOf(contenido.getCalificacion()),
                fechaEstrenoStr);
        System.out.println("Escribiendo en el archivo: " + linea);
        String lineaFinal;
        if (contenido instanceof Documental doc) {
            lineaFinal = linea + SEPARADOR + doc.getNarrador();
        } else {
            lineaFinal = "Película " + SEPARADOR + linea;
        }
        try {
            Files.writeString(Paths.get(NOMBRE_ARCHIVO),
                    lineaFinal + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (Exception e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

    }

    public static List<Contenido> leerContenido(){
        List<Contenido> contenido = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(Paths.get(NOMBRE_ARCHIVO));
            lineas.forEach(linea -> {
                String[] datos = linea.split("\\" + SEPARADOR);
                String tipoContenido = datos[0].trim();
                if (("PELICULA".equals(tipoContenido) && datos.length == 6) || ("DOCUMENTAL".equals(tipoContenido) && datos.length == 7)) {
                    String titulo = datos[0].trim();
                    int duracion = Integer.parseInt(datos[1].trim());
                    Genero genero = Genero.valueOf(datos[2].trim().toUpperCase());
                    double calificacion = datos[3].isBlank() ? 0 : Double.parseDouble(datos[3].trim());
                    LocalDate fechaEstreno = LocalDate.parse(datos[4].trim());
                    try {
                        Contenido nuevoContenido;
                        if ("PELICULA".equals(tipoContenido)) {
                            nuevoContenido = new Pelicula(titulo, duracion, genero, calificacion);
                        } else {
                            String narrador = datos[5].trim();
                            nuevoContenido = new Documental(titulo, duracion, genero, calificacion, narrador);
                        }
                        nuevoContenido.setFechaEstreno(fechaEstreno);
                        contenido.add(nuevoContenido);
                    } catch (PeliculaExistenteException e) {
                        System.out.println(e.getMessage());
                    }
                }
            });
        } catch (Exception e) {
            System.out.println("Error al cargar peliculas desde el archivo: " + e.getMessage());
        }
        return contenido;
    }
}
