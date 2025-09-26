package com.documentation.polymorphismEx;

public class ContaCorrente extends Conta {

    @Override
    public void sacar(double valor) {
        System.out.println("Conta Corrente! Sacar -> "+valor);
    }

    @Override
    public void depositar(double valor) {
        System.out.println("Conta Corrente! Depositar -> "+valor);
    }
}
