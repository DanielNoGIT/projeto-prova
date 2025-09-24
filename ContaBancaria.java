public class ContaBancaria {


    private String titular;
    private double saldo;

    public ContaBancaria (String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    } 

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor);
        }  else {
            System.out.println("Valor de depósito inválido.");
    }
}

    public boolean sacar (double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor);
            return true;
        } else {
            System.out.println("Saque não realizado. Verifique o valor ou saldo insuficiente.");
            return false;
        }
    }
    public String getTitular() {
    return this.titular;
}
}