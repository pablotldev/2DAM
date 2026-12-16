package simulacion_bancaria;

public class Cuenta {

  private double saldo;
  private int numero_reintegros = 0;

  public Cuenta() {
  }

  public Cuenta(double saldo) {
    this.saldo = saldo;
  }

  public synchronized double getSaldo() {
    return saldo;
  }

  public synchronized int getNumero_reintegros() {
    return numero_reintegros;
  }

  public synchronized boolean retirarSaldo(double retirarSaldo) {
    if (retirarSaldo < 0 || saldo < retirarSaldo)
      return false;
    saldo -= retirarSaldo;
    numero_reintegros++;
    return true;
  }

  public synchronized void ingresarSaldo(double ingresarSaldo) {
    if (ingresarSaldo < 0) {
      return;
    }
    saldo += ingresarSaldo;
  }

  @Override
  public String toString() {
    return "Cuenta [saldo=" + saldo + ", numero_reintegros=" + numero_reintegros + "]";
  }
}
