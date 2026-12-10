package es.dam.ud3;

import es.dam.ud3.model.Producto;
import es.dam.ud3.utils.Colors;

public class PruebaEventos {

  public static void main(String[] args) {

    Producto p = new Producto(1, "Teclado");
    p.setStockMin(3);
    p.setStock(10);

    //* Oyente (listener) 1: registro de todos los cambios
    p.addPropertyChangeListener((evt) -> {
      System.out.println(evt.getPropertyName() + ": " + evt.getOldValue() + " -> "
          + evt.getNewValue());
    });

    //*  Listener 2: aviso si el stock baja del mínimo
    p.addPropertyChangeListener((evt) -> {
      int newValue = (Integer) evt.getNewValue();
      if (newValue < p.getStockMin()) {
        System.out.println(Colors.YELLOW + "¡AVISO! " + Colors.BLUE + "Stock bajo de " + Colors.BRIGHT_CYAN
            + p.getDesc() + Colors.BLUE + ": quedan " + Colors.PURPLE + newValue);
      }
    });
    p.setStock(5);
    p.setStock(2);
    p.setStock(2); //? Mismo valor. ¿Avisa?
  }
}
