package es.dam.ud3.clientes.modelo;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.util.Arrays;

/**
 * Bean que representa a un cliente del sistema.
 * <p>
 * Contiene los datos básicos de identificación y facturación del cliente, así
 * como su condición de VIP y la lista de teléfonos de contacto. Sigue la
 * convención de JavaBeans: constructor sin argumentos, propiedades privadas y
 * métodos de acceso {@code get}/{@code set}.
 *
 * @author ₽akete
 * @version 1.0
 * @see java.beans.Introspector
 */
public class Cliente implements Serializable {
    /** Identificador de versión para la serialización. */
    private static final long serialVersionUID = 1L;

    /** Identificador único del cliente. */
    private int id;
    /** Nombre y apellidos del cliente. */
    private String nombre;
    /** Dirección de correo electrónico del cliente. */
    private String email;
    /** Límite de crédito concedido al cliente. */
    private double limiteCredito;
    /** Cantidad pendiente de pago por el cliente. */
    private double saldoPendiente;
    /** Indica si el cliente es VIP. */
    private boolean vip;
    /** Teléfonos de contacto del cliente. */
    private String[] telefonos;

    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    /**
     * Crea un cliente vacío con todos los valores por defecto.
     */
    public Cliente() {
    }

    /**
     * Crea un cliente con los datos básicos de identificación y crédito.
     *
     * @param email          dirección de correo electrónico del cliente
     * @param id             identificador único del cliente
     * @param limiteCredito  límite de crédito concedido
     * @param nombre         nombre y apellidos del cliente
     */
    public Cliente(int id, String nombre, String email, double limiteCredito) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.limiteCredito = limiteCredito;
    }

    /**
     * Obtiene el identificador del cliente.
     *
     * @return el identificador único del cliente
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador del cliente.
     *
     * @param id el nuevo identificador único
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del cliente.
     *
     * @return el nombre y apellidos del cliente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del cliente.
     *
     * @param nombre el nuevo nombre y apellidos
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el correo electrónico del cliente.
     *
     * @return la dirección de correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electrónico del cliente.
     *
     * @param email la nueva dirección de correo electrónico
     * @throws PropertyVetoException 
     */
    public void setEmail(String newEmail) throws PropertyVetoException {
        String oldEmail = this.email;
        vcs.fireVetoableChange("Email", oldEmail, newEmail);
        this.email = newEmail;
    }

    /**
     * Obtiene el límite de crédito del cliente.
     *
     * @return el límite de crédito concedido
     */
    public double getLimiteCredito() {
        return limiteCredito;
    }

    /**
     * Establece el límite de crédito del cliente.
     *
     * @param limiteCredito el nuevo límite de crédito
     */
    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    /**
     * Obtiene el saldo pendiente del cliente.
     *
     * @return la cantidad pendiente de pago
     */
    public double getSaldoPendiente() {
        return saldoPendiente;
    }

    /**
     * Establece el saldo pendiente del cliente.
     *
     * @param saldoPendiente la nueva cantidad pendiente de pago
     */
    public void setSaldoPendiente(double newSaldoPendiente) {
        double oldSaldoPendiente = this.saldoPendiente;
        this.saldoPendiente = newSaldoPendiente;
        pcs.firePropertyChange("Saldo Pendiente", oldSaldoPendiente, newSaldoPendiente);
    }

    /**
     * Indica si el cliente es VIP.
     *
     * @return {@code true} si el cliente es VIP, {@code false} en caso contrario
     */
    public boolean isVip() {
        return vip;
    }

    /**
     * Establece la condición de VIP del cliente.
     *
     * @param vip {@code true} para marcar al cliente como VIP
     */
    public void setVip(boolean vip) {
        this.vip = vip;
    }

    /**
     * Obtiene todos los teléfonos de contacto del cliente.
     *
     * @return el array de teléfonos, o {@code null} si no se ha asignado
     */
    public String[] getTelefonos() {
        return telefonos;
    }

    /**
     * Establece todos los teléfonos de contacto del cliente.
     *
     * @param telefonos el nuevo array de teléfonos
     */
    public void setTelefonos(String[] telefonos) {
        this.telefonos = telefonos;
    }

    /**
     * Obtiene el teléfono situado en la posición indicada.
     *
     * @param i índice del teléfono dentro del array
     * @return el teléfono almacenado en esa posición
     * @throws ArrayIndexOutOfBoundsException si el índice está fuera de rango
     * @throws NullPointerException           si no se ha asignado el array de teléfonos
     */
    public String getTelefonos(int i) {
        return telefonos[i];
    }

    /**
     * Modifica el teléfono situado en la posición indicada.
     *
     * @param i        índice del teléfono dentro del array
     * @param telefono el nuevo número de teléfono
     * @throws ArrayIndexOutOfBoundsException si el índice está fuera de rango
     * @throws NullPointerException           si no se ha asignado el array de teléfonos
     */
    public void setTelefonos(int i, String telefono) {
        telefonos[i] = telefono;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(listener);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        vcs.addVetoableChangeListener(listener);
    }

    public void removeVetoableChangeListener(VetoableChangeListener listener) {
        vcs.removeVetoableChangeListener(listener);
    }

    /**
     * Devuelve una representación textual de todos los datos del cliente.
     *
     * @return cadena con los valores de todas las propiedades del cliente
     */
    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", email=" + email + ", limiteCredito=" + limiteCredito
                + ", saldoPendiente=" + saldoPendiente + ", vip=" + (vip ? "Si"
                        : "No")
                + ", telefonos=" + Arrays.toString(telefonos)
                + "]";
    }

}