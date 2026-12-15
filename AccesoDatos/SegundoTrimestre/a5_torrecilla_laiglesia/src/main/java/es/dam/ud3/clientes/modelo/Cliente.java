package es.dam.ud3.clientes.modelo;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Arrays;

public class Cliente implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String email;
    private double limiteCredito;
    private double saldoPendiente;
    private boolean vip;
    private String[] telefonos;

    private transient LocalDateTime ultimaConsulta;

    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    public Cliente() {
    }

    public Cliente(int id, String nombre, String email, double limiteCredito) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.limiteCredito = limiteCredito;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String newEmail) throws PropertyVetoException {
        String oldEmail = this.email;
        vcs.fireVetoableChange("Email", oldEmail, newEmail);
        this.email = newEmail;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public double getSaldoPendiente() {
        this.ultimaConsulta = LocalDateTime.now();
        return saldoPendiente;
    }

    public void setSaldoPendiente(double newSaldoPendiente) {
        double oldSaldoPendiente = this.saldoPendiente;
        this.saldoPendiente = newSaldoPendiente;
        pcs.firePropertyChange("Saldo Pendiente", oldSaldoPendiente, newSaldoPendiente);
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public String[] getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(String[] telefonos) {
        this.telefonos = telefonos;
    }

    public String getTelefonos(int i) {
        return telefonos[i];
    }

    public void setTelefonos(int i, String telefono) {
        telefonos[i] = telefono;
    }

    public LocalDateTime getUltimaConsulta() {
        return ultimaConsulta;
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

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", email=" + email + ", limiteCredito=" + limiteCredito
                + ", saldoPendiente=" + saldoPendiente + ", vip=" + (vip ? "Si"
                        : "No")
                + ", telefonos=" + Arrays.toString(telefonos)
                + ", ultimaConsulta=" + ultimaConsulta + "]";
    }

}