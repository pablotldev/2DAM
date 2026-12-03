package es.dam.ud3;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import es.dam.ud3.model.Producto;
import es.dam.ud3.utils.Colors;

public class PruebaInstrospeccion {

  public static void main(String[] args) throws IntrospectionException {

    BeanInfo info = Introspector.getBeanInfo(Producto.class, Object.class);
    for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
      System.out
          .println(Colors.GREEN + pd.getName() + " -> " + Colors.BRIGHT_GREEN + pd.getPropertyType().getSimpleName());
    }

  }

}
