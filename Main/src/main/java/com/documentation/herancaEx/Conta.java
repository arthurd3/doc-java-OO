package com.documentation.herancaEx;

/**
 * No Modelo de Heranca OO , a Classe Conta seria considerada
 * a classe pai , pois define metodos e atributos , ela tem um comportamento
 * a ser herdado.
*/
public class Conta {

    private double saldo;

    public void sacar(double valor){
        System.out.println("Sacar -> "+valor);
    }

    public void depositar(double valor){
        System.out.println("Depositar -> "+valor);
    }

}
