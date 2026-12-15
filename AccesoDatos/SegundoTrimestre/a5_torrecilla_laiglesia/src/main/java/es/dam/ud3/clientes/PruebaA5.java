package es.dam.ud3.clientes;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.beans.PropertyVetoException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import es.dam.ud3.clientes.modelo.Cliente;
import es.dam.ud3.clientes.utils.Colors;
import es.dam.ud3.clientes.utils.ValidadorEmail;

public class PruebaA5 {

  private static final String FILE_SER = "cliente.ser";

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

    Cliente cliA5 = new Cliente();
    cliA5.setTelefonos(new String[] { "123 456 789", "987 654 321" });
    cliA5.setSaldoPendiente(100);
    IO.println("\n" + Colors.GREEN + "Saldo del Cliente 5: " + cliA5.getSaldoPendiente());
    cliA5.addPropertyChangeListener(
        evt -> System.out.println(Colors.GRAY + "OYENTE: Nuevo saldo: " + evt.getNewValue() + "€"));

    try (ObjectOutputStream oOS = new ObjectOutputStream(new FileOutputStream(FILE_SER))) {
      oOS.writeObject(cliA5);
    } catch (IOException e) {
      System.err.println(Colors.RED + "No se ha podido guardar el objeto: " + e.getMessage());
    }

    Cliente cliRec = null;
    try (ObjectInputStream oIS = new ObjectInputStream(new FileInputStream(FILE_SER))) {
      cliRec = (Cliente) oIS.readObject();
    } catch (IOException e) {
      System.err.println(Colors.RED + "No se ha podido recuperar el objeto: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.err.println(Colors.RED + "No se ha encontrado la clase Cliente: " + e.getMessage());
    }

    System.out.println(Colors.BLUE + "Cliente original: " + Colors.PURPLE + cliA5);
    System.out.println(Colors.BLUE + "Cliente recuperado: " + Colors.CYAN + cliRec);

    cliA5.setSaldoPendiente(200);
    cliRec.setSaldoPendiente(200);
    // El oyente no se ejecuta en el cliente recuperado porque las expresiones lambdas no se guardan en un objeto serializado

    // No se ha podido recuperar el objeto: es.dam.ud3.clientes.modelo.Cliente; local class incompatible: stream classdesc serialVersionUID = 1, local class serialVersionUID = 2. Los objetos serializados deben tener la misma serialVersionUID. En caso de no tener la misma versión, a la hora de leer ese dato falla al no poder deserializarlo.

  }
}