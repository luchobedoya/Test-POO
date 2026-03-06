package main.play.excepcion;

/**
 * Excepción lanzada cuando se intenta agregar una película que ya existe en la plataforma.
 *
 * <p>Esta excepción es de tipo {@code RuntimeException}, por lo que no requiere ser declarada
 * en la firma del método ni capturada obligatoriamente.</p>
 *
 * @author Luis-Bedoya
 * @see RuntimeException
 */
public class PeliculaExistenteException extends RuntimeException {

    private static final String MENSAJE_TEMPLATE = "La película '%s' ya existe en la plataforma.";

    /**
     * Crea una nueva instancia de la excepción con el título de la película duplicada.
     *
     * @param titulo el título de la película que ya existe
     */
    public PeliculaExistenteException(String titulo) {
        super(String.format(MENSAJE_TEMPLATE, titulo));
    }

    /**
     * Crea una nueva instancia de la excepción con el título y una causa.
     *
     * @param titulo el título de la película que ya existe
     * @param cause la causa de la excepción
     */
    public PeliculaExistenteException(String titulo, Throwable cause) {
        super(String.format(MENSAJE_TEMPLATE, titulo), cause);
    }
}
