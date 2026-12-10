package es.dam.ud3.clientes;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.beans.PropertyVetoException;
import java.util.ArrayList;
import java.util.List;

import es.dam.ud3.clientes.modelo.Cliente;
import es.dam.ud3.clientes.utils.Colors;
import es.dam.ud3.clientes.utils.ValidadorEmail;

public class PruebaA4 {

  private static final List<String> EMAILS = List.of(
      "nuevoemail@email.es",
      "nuevoemail2@email.es",
      "nuevo@email",
      "nuevo@email@es",
      "");

  public static void main(String[] args) throws IntrospectionException {

    Cliente cli = new Cliente();
    cli.setNombre("Cliente 1");
    cli.setTelefonos(new String[] { "123 456 789", "987 654 321" });
    cli.setTelefonos(1, "611 109 644");
    cli.setLimiteCredito(5000);

    System.out
        .println(Colors.YELLOW + "Teléfono de " + Colors.BLUE + "Juan Atahona Mojonero: " + Colors.BRIGHT_PURPLE
            + cli.getTelefonos(1) + Colors.BRIGHT_CYAN);

    BeanInfo info = Introspector.getBeanInfo(Cliente.class, Object.class);
    for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
      System.out.println(pd.getName() + " -> " + pd.getPropertyType().getSimpleName());
    }

    cli.addPropertyChangeListener(evt -> {
      double newSaldo = (Double) evt.getNewValue();
      if (newSaldo > cli.getLimiteCredito()) {
        System.out.println(Colors.YELLOW + "AVISO: " + cli.getNombre() + " supera su límite de crédito en "
            + Colors.PURPLE + (newSaldo - cli.getLimiteCredito()) + " €");
      }
    });

    List<String> historial = new ArrayList<>();
    cli.addPropertyChangeListener(evt -> {
      historial.add("saldoPendiente: " + (Double) evt.getOldValue() + " -> " + (Double) evt.getNewValue());
    });

    cli.setSaldoPendiente(4000);
    cli.setSaldoPendiente(6000);
    cli.setSaldoPendiente(6000);

    cli.addVetoableChangeListener(new ValidadorEmail());
    for (String email : EMAILS) {
      try {
        cli.setEmail(email);
        System.out.println(Colors.GREEN + "Email " + email + " válido");
      } catch (PropertyVetoException e) {
        System.out.println(Colors.RED + "Email " + email + " inválido");
      }
    }

    System.out.println(Colors.BLUE + "--- HISTORIAL ---");
    for (String h : historial) {
      System.out.println(Colors.PURPLE + h);
    }

    // ¿Qué pasa si llamas a setSaldoPendiente con el mismo valor que ya tenía? ¿Por qué?
    // No cambia el saldo, porque PropertyChangeSupport comprueba si son diferentes, y al no serlos, no se ejecuta el cambio

  }
}