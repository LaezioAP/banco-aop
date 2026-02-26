package br.com.laezio.aspect;

import br.com.laezio.conta.Conta;

public aspect VerificacaoSaldoAspect {

    pointcut saque(Conta conta, int valor) :
        execution(* br.com.laezio.conta.Conta.Sacar(int))
        && this(conta)
        && args(valor);

    void around(Conta conta, int valor) : saque(conta, valor) {

        if (conta.Saldo < valor) {
            System.out.println("ERRO: Saldo insuficiente!");
            System.out.println("Saldo: " + conta.Saldo);
            System.out.println("Tentativa: " + valor);
            return;
        }

        proceed(conta, valor);
    }
}