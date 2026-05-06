public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial){
        this.saldo = saldoInicial;
    }


    public void retirar(double monto) throws SaldoInsuficienteException {
      if (monto > saldo) {
            // "throw" lanza la excepción manualmente en ese momento exacto.
            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Saldo actual: " + saldo);
        }

        saldo -= monto;
    }
 
    public double getSaldo() { return saldo; }
}