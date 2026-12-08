package model;

/**
 * Excepción que se lanza cuando no hay Woks disponibles para preparar.
 * Se utiliza cuando la lista de pendientes está vacía.
 */
public class WokNoDisponibleException extends RuntimeException {
    /**
     * Crea una nueva excepción con un mensaje personalizado.
     */
    public WokNoDisponibleException(String message) {
        super(message);
    }
}
