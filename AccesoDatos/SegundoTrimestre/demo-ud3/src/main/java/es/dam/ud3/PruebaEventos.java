package es.dam.ud3;

import es.dam.ud3.model.Producto;
import es.dam.ud3.utils.Colors;

public class PruebaEventos {

  public static void main(String[] args) {

    Producto p = new Producto(1, "Teclado");
    p.setStockMin(3);
    p.setStock(10);

    //* Oyente (listener) 1: registro de todos los cambios
    p.addPropertyChangeListener((propertyChangeEvent) -> {
      System.out.println(propertyChangeEvent.getPropertyName() + ": " + propertyChangeEvent.getOldValue() + " -> "
          + propertyChangeEvent.getNewValue());
    });

    //*  Listener 2: aviso si el stock baja del mínimo
    p.addPropertyChangeListener((propertyChangeEvent) -> {
      int nu = (Integer) propertyChangeEvent.getNewValue();
      if (nu < p.getStockMin()) {
        System.out.println(Colors.YELLOW + "¡AVISO! " + Colors.BLUE + "Stock bajo de " + Colors.BRIGHT_CYAN
            + p.getDesc() + Colors.BLUE + ": quedan " + Colors.PURPLE + nu);
      }
    });
    p.setStock(5);
    p.setStock(2);
    p.setStock(2); //? Mismo valor. ¿Avisa?
  }
}
