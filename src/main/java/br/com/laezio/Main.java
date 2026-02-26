package br.com.laezio;

import br.com.laezio.conta.Conta;
import br.com.laezio.conta.ContaInvestimento;
import br.com.laezio.conta.ContaPoupanca;

public class Main {
    public static void main(String[] args) {

        System.out.println("Conta 1 - Normal");

        Conta conta1 = new Conta();
        conta1.TipoConta = 1;
        conta1.TipoDeCliente = "Pessoa Física";
        conta1.DataAbertura = "01/01/2024";
        conta1.Saldo = 1000;

        conta1.Sacar(2000);
        System.out.println("============================");
        conta1.Sacar(500);

        System.out.println("============================");
        System.out.println("Conta 2 - Investimento");

        ContaInvestimento conta2 = new ContaInvestimento();
        conta2.Saldo = 100;
        conta2.Sacar(100);
        System.out.println("============================");
        conta2.Sacar(50);

        System.out.println("============================");
        System.out.println("Conta 3 - Poupança");
        Conta conta3 = new ContaPoupanca();
        conta3.Saldo = 500;
        conta3.Sacar(500);
        System.out.println("============================");
        conta3.Sacar(100);

    }
}