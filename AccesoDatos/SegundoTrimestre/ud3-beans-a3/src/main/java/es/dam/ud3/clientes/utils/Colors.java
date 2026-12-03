package es.dam.ud3.clientes.utils;

/**
 * Constantes con secuencias de escape ANSI para colorear la salida por consola.
 * <p>
 * Cada constante contiene el código ANSI que activa el color correspondiente.
 * Conviene usar {@link #RESET} al final de cada mensaje para restaurar el color
 * original de la consola.
 *
 * @author ₽akete
 * @version 1.0
 */
public final class Colors {

  /** Restaura los colores por defecto de la consola. */
  public static final String RESET = "\u001B[0m";
  /** Color blanco brillante. */
  public static final String WHITE = "\u001B[97;1m";
  /** Color rojo. */
  public static final String RED = "\u001B[31;1m";
  /** Color verde. */
  public static final String GREEN = "\u001B[32;1m";
  /** Color azul. */
  public static final String BLUE = "\u001B[34;1m";
  /** Color amarillo. */
  public static final String YELLOW = "\u001B[33;1m";
  /** Color púrpura. */
  public static final String PURPLE = "\u001B[35;1m";
  /** Color cian. */
  public static final String CYAN = "\u001B[36;1m";
  /** Color gris. */
  public static final String GRAY = "\u001B[90;1m";

  /** Color rojo brillante. */
  public static final String BRIGHT_RED = "\u001B[91;1m";
  /** Color verde brillante. */
  public static final String BRIGHT_GREEN = "\u001B[92;1m";
  /** Color amarillo brillante. */
  public static final String BRIGHT_YELLOW = "\u001B[93;1m";
  /** Color azul brillante. */
  public static final String BRIGHT_BLUE = "\u001B[94;1m";
  /** Color púrpura brillante. */
  public static final String BRIGHT_PURPLE = "\u001B[95;1m";
  /** Color cian brillante. */
  public static final String BRIGHT_CYAN = "\u001B[96;1m";

  /**
   * Constructor privado para impedir la instanciación de esta clase de utilidades.
   */
  private Colors() {
  }

}