package main.play;

import main.play.contenido.Genero;

public record ResumenContenido(String titulo,
                               int duracion,
                               Genero genero) {
        public ResumenContenido(String titulo, int duracion, Genero genero) {
            this.titulo = titulo;
            this.duracion = duracion;
            this.genero = genero;
        }
}
