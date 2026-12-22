public class ContaBancaria {
    private double saldo;
    private double limiteChequeEspecial;

    public ContaBancaria(double valorInicial) {
        this.saldo = valorInicial;

        if (saldo <= 500) {
            this.limiteChequeEspecial = 50;
        } else {
            this.limiteChequeEspecial = saldo / 2;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void depositar(double valor) {
        if (saldo < 0) {
            saldo += saldo * 0.2;
        }

        this.saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= saldo + limiteChequeEspecial) {
            saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    public boolean consultarespecial() {
        if (saldo < 0) return true;
        else return false;
    }

    public boolean pagarBoleto(double valor) {
        return sacar(valor);
    }
}
