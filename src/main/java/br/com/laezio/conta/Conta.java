package br.com.laezio.conta;

public class Conta {
    public int TipoConta;
    public String TipoDeCliente;
    public String DataAbertura;
    public int Saldo;

    public void Sacar(int valor) {
        this.Saldo -= valor;
        System.out.println("Saque realizado com sucesso!");
        System.out.println("Saldo atual: " + this.Saldo);
    }

    public void Depositar(int valor) {
        this.Saldo += valor;
        System.out.println("Depósito realizado com sucesso!");
    }
}
