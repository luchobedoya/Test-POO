package main.play.plataforma;

import main.play.ResumenContenido;
import main.play.contenido.Contenido;
import main.play.contenido.Documental;
import main.play.contenido.Genero;
import main.play.contenido.Pelicula;
import main.play.excepcion.PeliculaExistenteException;
import main.play.util.FileUtils;

import java.util.*;

public class Plataforma {
    private String nombre;
    private List<Contenido> contenido;
    private Map<Contenido,Integer> visualizaciones;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
        this.visualizaciones = new HashMap<>();
    }

    public void agregar(Contenido elementoContenido) {
        Contenido contenido = this.buscarPorTitulo(elementoContenido.getTitulo());
        if (contenido != null){
            throw new PeliculaExistenteException(elementoContenido.getTitulo());
        }
        this.contenido.add(elementoContenido);
        FileUtils.escribirContenido(elementoContenido);
    }

    public void reproducir(Contenido contenido) {
        contenido.reproducir();
        this.contarVisualizacion(contenido);
        System.out.println("Visualizaciones de " + contenido.getTitulo() + ": " + visualizaciones.get(contenido));
    }

    private void contarVisualizacion(Contenido contenido) {
        int conteoActual = visualizaciones.getOrDefault(contenido, 0);
        this.visualizaciones.put(contenido, this.visualizaciones.getOrDefault(contenido, conteoActual) + 1);
    }

    public void mostrarTiTulos() {
        /*for (Contenido pelicula : contenido) {
            System.out.println(pelicula.getTitulo());
        }*/
        contenido.forEach(contenido -> System.out.println(contenido.getTitulo()));
    }

    public List<String> mostrarTiTulosMap() {
        return contenido.stream().map(Contenido::getTitulo).toList();
    }

    public List<ResumenContenido> getResumenContenido() {
        return contenido.stream()
                .map(contenido -> new ResumenContenido(contenido.getTitulo(),
                        contenido.getDuracion(),
                        contenido.getGenero())).toList();
    }

    public void eliminar(Contenido contenido){
        boolean removed = this.contenido.remove(contenido);
    }

    public Contenido buscarPorTitulo(String titulo) {
       /* for (Contenido pelicula : contenido) {
            if (pelicula.getTitulo().equalsIgnoreCase(titulo)){
                return pelicula;
            }
        }*/

        return contenido.stream()
                .filter(contenido -> contenido.getTitulo()
                        .equalsIgnoreCase(titulo)).findFirst()
                        .orElse(null);
    }

    public List<Contenido> buscarPorGeneroXArrayList(Genero genero) {
        List<Contenido> peliculasEncontradas = new ArrayList<>();
        for (Contenido contenido : this.contenido) {
            if (contenido.getGenero().equals(genero)){
                peliculasEncontradas.add(contenido);
            }
        }
        return peliculasEncontradas;
    }

    public List<Contenido> buscarPorGeneroXStream(String genero) {
        List<Contenido> list = contenido.stream()
                .filter(contenido -> contenido.getGenero().equals(genero)).toList();
        return list;
    }

    public List<Contenido> buscarPorGeneroXStreamEnum(Genero genero) {
                                return contenido.stream()
                                        .filter(contenido -> contenido.getGenero()
                                                .equals(genero)).toList();
    }

    public int getDuracionTotal() {
        return contenido.stream().mapToInt(Contenido::getDuracion).sum();
    }

    public List<Contenido> buscarPorCalificacion(double calificacionMinima) {
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Contenido::getCalificacion).reversed())
                .toList();
    }

    public List<Pelicula> getPeliculas() {
        return contenido.stream()
                .filter(contenido -> contenido instanceof Pelicula)
                .map(contenidoFiltrado -> (Pelicula) contenidoFiltrado)
                .toList();
    }

    public List<Documental> getDocumentales() {
        return contenido.stream()
                .filter(contenido -> contenido instanceof Documental)
                .map(contenidoFiltrado -> (Documental) contenidoFiltrado)
                .toList();
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Contenido> getContenido() {
        return contenido;
    }

   /* public void setContenido(List<Contenido> contenido) {
        this.contenido = contenido;
    }*/
}
