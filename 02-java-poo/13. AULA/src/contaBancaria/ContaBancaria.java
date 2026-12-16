package contaBancaria;
// diferença da classe é a superlotação de código e distribui
import java.util.Scanner;

public class ContaBancaria {

    Scanner sc = new Scanner(System.in);

    // atributos
    private String titular;
    private int numeroAgencia;
    private int numeroConta;
    private double saldo;
    
    // construtor
    public ContaBancaria(String titular, int numeroAgencia, int numeroConta) {

        this.titular = titular;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta; 
        this.saldo = 0.0;
    }

    // métodos

        // Modificações da aula 13

    public Scanner getSc() {
    return sc;
    }

    public String getTitular() {
    return titular;
    }

    public int getNumeroAgencia() {
        return numeroAgencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String titular) {
        System.out.println("Digite o nome do titular: ");
            if (titular.isBlank()) {
                System.out.println("Nome do Titular inválido");
                return;
            }
            titular = this.titular;
            System.out.println("Bem vindo(a) " + this.titular + "!");
            
    }
    public void depositar(Scanner sc, double valor){
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito");
            return;
        }
        else
        {
            saldo += valor;
        }
    }
    
    public void sacar(Scanner sc, double valor){

        if(valor <= 0) {
            System.out.println("valor inválido para saque.");
        }
        if(valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");
        }
    }
}