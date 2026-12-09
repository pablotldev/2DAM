package es.dam.ud3;

import java.beans.PropertyVetoException;

import es.dam.ud3.model.Producto;
import es.dam.ud3.model.ValidadorPrecio;
import es.dam.ud3.utils.Colors;

public class PruebaVeto {

  public static void main(String[] args) {

    Producto p = new Producto(1, "Teclado");
    p.addVetoableChangeListener(new ValidadorPrecio());

    double[] prices = { 20, 25, -5, 100 };
    for (double d : prices) {
      try {
        p.setPvp(d);
        System.out.println(Colors.GREEN + "Aceptado: " + p.getPvp());
      } catch (PropertyVetoException e) {
        System.err.println(Colors.RED + "Vetado: " + e.getMessage() + " -> sigue en " + p.getPvp());
      }
    }
  }

}
