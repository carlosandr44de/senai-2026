package ListaExercicios03;

public class ContaBancaria {
    private String titular;
    private int agencia;
    private int conta;
    private double saldo;

    public ContaBancaria(String titular, int agencia, int conta, double depositoInicial) {
        this.titular = titular;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = depositoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getConta() {
        return conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0 || valor > this.saldo) {
            System.out.println("Saque inválido ou saldo insuficiente.");
            return;
        }
        this.saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null || valor <= 0 || valor > this.saldo) {
            System.out.println("Transferência inválida ou saldo insuficiente.");
            return;
        }
        this.saldo -= valor;
        destino.depositar(valor);
    }
}