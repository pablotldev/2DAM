package es.dam.ud3.clientes;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

import es.dam.ud3.clientes.model.Cliente;
import es.dam.ud3.clientes.utils.Colors;

public class PruebaA3 {

  public static void main(String[] args) throws IntrospectionException {

    Cliente cli = new Cliente();
    cli.setTelefonos(new String[] { "123456789", "987654321" });
    cli.setTelefonos(1, "611109644");

    System.out
        .println(Colors.YELLOW + "Teléfono de " + Colors.BLUE + "Juan Atahona Mojonero: " + Colors.BRIGHT_PURPLE
            + cli.getTelefonos(1) + Colors.BRIGHT_CYAN);

    BeanInfo info = Introspector.getBeanInfo(Cliente.class, Object.class);
    for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
      System.out.println(pd.getName() + " -> " + pd.getPropertyType().getSimpleName());
    }
    // Aparecen los nombres de los atributos, no de los getters. Como el atributo se llama vip, muestra ese nombre, no el del getter
  }

}
