import main.play.ResumenContenido;
import main.play.contenido.Contenido;
import main.play.contenido.Documental;
import main.play.contenido.Genero;
import main.play.contenido.Pelicula;
import main.play.excepcion.PeliculaExistenteException;
import main.play.plataforma.Plataforma;
import main.play.util.FileUtils;
import main.play.util.ScannerUtils;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static final String NOMBRE_PLATAFORMA = "movie-play";
    public static final String VERSION = "1.0.0";
    public static final int ZERO = 0;
    public static final int AGREGAR = 1;
    public static final int MOSTRAR_TODO = 2;
    public static final int BUSCAR_POR_TITULO = 3;
    public static final int ELIMINAR = 4;
    public static final int BUSCAR_POR_GENERO = 5;
    public static final int VER_POPULARES = 6;
    public static final int REPRODUCIR = 7;
    public static final int BUSCAR_POR_TIPO = 8;
    public static final int SALIR = 9;
    public static final String SEPARADOR = "|";

    public static void main(String[] args) {
        System.out.println("Hola " + NOMBRE_PLATAFORMA +  "! 🍿 v." + VERSION);
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        cargarPeliculas(plataforma);

        System.out.println("Mas de " + plataforma.getDuracionTotal() + " minutos de entretenimiento!");

        // 1. Agregar contenido
        // 2. Mostrar todo
        // 3. Buscar por titulo
        // 4. Eliminar
        // 5. Salir

        while (true){
            int opcionElegida = ScannerUtils.capturarNumero("""
                    Ingrese una de las siguientes Opciones:
                    1. Agregar contenido
                    2. Mostrar todo
                    3. Buscar por titulo
                    4. Eliminar
                    5. Géneros
                    6. Ver populares
                    7. Reproducir
                    8. Buscar por tipo
                    9. Salir""");
            System.out.println("Opción Elegida: " + opcionElegida);
           /* if (opcionElegida == 1) {
                String nombre = ScannerUtils.capturarTexto("Nombre del contenido");
                String genero = ScannerUtils.capturarTexto("Genero del contenido");
                int duracion = ScannerUtils.capturarNumero("Duraccion del contenido");
                double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");
                plataforma.agregar(new Contenido(nombre, duracion, genero, calificacion));
            }
            if (opcionElegida == SALIR) {
                System.exit(ZERO);
            }*/

            switch (opcionElegida) {
                case AGREGAR -> {
                    int tipoDeContenido = ScannerUtils.capturarNumero("Que tipo de contenido desea agregar? 1. Pelicula\n  2. Documental\n");
                    String nombre = ScannerUtils.capturarTexto("Nombre del contenido");
                    Genero genero = ScannerUtils.capturarGenero("Genero del contenido");
                    int duracion = ScannerUtils.capturarNumero("Duraccion del contenido");
                    double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");
                    try {
                        if (tipoDeContenido == 1){
                            plataforma.agregar(new Pelicula(nombre, duracion, genero, calificacion));
                        } else {
                            String narrador = ScannerUtils.capturarTexto("Narrador del documental");
                            plataforma.agregar(new Documental(nombre, duracion, genero, calificacion, narrador));
                        }
                    } catch (PeliculaExistenteException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case MOSTRAR_TODO -> {
                    //Ejemplo con forEach
                   // plataforma.mostrarTiTulos();

                    //Ejemplo con map
                    //List<String> titulos = plataforma.mostrarTiTulosMap();

                    //Ejemplo con record
                    List<ResumenContenido> titulos = plataforma.getResumenContenido();
                    titulos.forEach(System.out::println);
                }
                case BUSCAR_POR_TITULO -> {
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a buscar:");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreBuscado);
                    if (contenido != null) {
                        System.out.println(contenido.obtenerFichaTecnica());
                    } else {
                        System.out.println(nombreBuscado + " no existe desde de " + plataforma.getNombre());
                    }
                }
                case ELIMINAR -> {
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a Eliminar:");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreBuscado);
                    if (contenido != null) {
                        String nombrePeliculaEliminada = contenido.getTitulo();
                        plataforma.eliminar(contenido);
                        System.out.println(nombrePeliculaEliminada + " ha sido eliminada de " + plataforma.getNombre());
                    } else {
                        System.out.println(nombreBuscado + " no existe desde de " + plataforma.getNombre());
                    }
                }
                case BUSCAR_POR_GENERO -> {
                    Genero generoBuscado = ScannerUtils.capturarGenero("Genero del contenido a buscar");
                    var peliculasEncontradas = plataforma.buscarPorGeneroXStreamEnum(generoBuscado);
                    if (peliculasEncontradas.isEmpty()) {
                        System.out.println("No se encontraron Contenido del genero " + generoBuscado);
                    } else {
                        System.out.println("Contenido encontradas del genero " + generoBuscado);
                        peliculasEncontradas.forEach(contenido -> System.out.println(contenido.getTitulo()));
                    }
                }
                case VER_POPULARES -> {
                    var peliculasPopulares = plataforma.buscarPorCalificacion(4);
                    if (peliculasPopulares.isEmpty()) {
                        System.out.println("No se encontraron peliculas populares");
                    } else {
                        System.out.println("Contenido populares:");
                        peliculasPopulares.forEach(contenido -> System.out.println(contenido.getTitulo() + " - Calificacion: " + contenido.getCalificacion()));
                    }
                }
                case REPRODUCIR -> {
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a reproducir:");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreBuscado);
                    if (contenido != null) {
                        plataforma.reproducir(contenido);
                    } else {
                        System.out.println(nombreBuscado + " no existe desde de " + plataforma.getNombre());
                    }
                }
                case BUSCAR_POR_TIPO -> {
                    int tipoDeContenido = ScannerUtils.capturarNumero("Que tipo de contenido desea buscar? 1. Pelicula\n  2. Documental\n");
                    String nombreBuscado = ScannerUtils.capturarTexto("Nombre del contenido a buscar:");
                    Contenido contenido = plataforma.buscarPorTitulo(nombreBuscado);
                    if (contenido != null) {
                        if ((tipoDeContenido == 1 && contenido instanceof Pelicula) || (tipoDeContenido == 2 && contenido instanceof Documental)) {
                            System.out.println(contenido.obtenerFichaTecnica());
                        } else {
                            System.out.println(nombreBuscado + " no es del tipo seleccionado.");
                        }
                    } else {
                        System.out.println(nombreBuscado + " no existe desde de " + plataforma.getNombre());
                    }
                }
                case SALIR -> {
                    System.exit(ZERO);
                }
            }
        }


       /* String nombre = ScannerUtils.capturarTexto("Nombre del contenido");
        String genero = ScannerUtils.capturarTexto("Genero del contenido");
        int duracion = ScannerUtils.capturarNumero("Duraccion del contenido");
        double calificacion = ScannerUtils.capturarDecimal("Calificacion del contenido");
*/
        //Instanciar un objeto
      /*  Contenido pelicula = new Contenido(nombre, duracion, genero);
        Contenido peliculaAdicional = new Contenido("Matrix Revolution", 300, "Ciencia ficcion");
*/
        //pelicula.getTitulo();
        //pelicula.setTitulo("Matrix");

       /* pelicula.titulo = nombre;
        pelicula.fechaEstreno = LocalDate.of(2000,8,25);
        pelicula.genero = genero;
        pelicula.calificar(calificacion);
        pelicula.duracion = duracion;*/


        /*plataforma.agregar(pelicula);
        plataforma.agregar(peliculaAdicional);
        System.out.println("Numero de elementos en la plataforma  => " + plataforma.getContenido().size());
        plataforma.eliminar(peliculaAdicional);
        System.out.println("Numero de elementos en la plataforma  => " + plataforma.getContenido().size());
        plataforma.mostrarTiTulos();
        System.out.println();
        System.out.println("--------------------------------------");*/
        //System.out.println(pelicula.obtenerFichaTecnica());






      /*  Usuario usuario = new Usuario("Luis", "luis@luis.com");
        usuario.nombre = "Luis";
        usuario.fechaRegistro = LocalDateTime.now();*/

       // System.out.println(pelicula.obtenerFichaTecnica());
        //System.out.println(usuario.fechaRegistro);



        /*Scanner scanner = new Scanner(System.in);
        System.out.println("Cual es tu nombre?");
        String nombre = scanner.nextLine();
        System.out.println("Hola " + nombre + " Esto es un demo");
        System.out.println(nombre + " cuantos años tienes?");
        int edad = scanner.nextInt();
        System.out.println(nombre + " puedes ver contenido +" + edad);*/
    }
    /**
     * Carga películas desde un archivo de texto y las agrega a la plataforma.
     * El archivo debe tener el formato: Título | Duración | Género | Calificación | Fecha
     *
     * @param plataforma La plataforma a la que se agregarán las películas
     */
    private static void cargarPeliculas(Plataforma plataforma) {
        plataforma.getContenido().addAll(FileUtils.leerContenido());

/*
        plataforma.agregar(new Contenido("Shrek", 90, Genero.ANIMACION));
        plataforma.agregar(new Contenido("Inception", 148, Genero.CIENCIA_FICCION, 4.8));
        plataforma.agregar(new Contenido("Titanic", 195, Genero.DRAMA, 4.6));
        plataforma.agregar(new Contenido("John Wick", 101, Genero.ACCION, 4.2));
        plataforma.agregar(new Contenido("El Conjuro", 112, Genero.TERROR, 3.0));
        plataforma.agregar(new Contenido("Coco", 105, Genero.ANIMACION, 4.7));
        plataforma.agregar(new Contenido("Interstellar", 169, Genero.CIENCIA_FICCION, 5));
        plataforma.agregar(new Contenido("Joker", 122, Genero.DRAMA, 4.3));
        plataforma.agregar(new Contenido("Toy Story", 81, Genero.ANIMACION, 4.5));
        plataforma.agregar(new Contenido("Avengers: Endgame", 181, Genero.CIENCIA_FICCION, 4.9));*/
    }
}