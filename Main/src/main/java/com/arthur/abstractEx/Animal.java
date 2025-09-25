package com.arthur.abstractEx;

/**
 * Classes abstratas não podem ser instanciadas, como já dito, elas servem apenas para que outras classes
 * usem-na como modelo (herdem os atributos/propriedades e métodos delas).
 * Elas podem ter métodos abstratos ou não abstratos. Os métodos abstratos não
 * podem ter corpo, ou seja, deve-se declarar apenas a assinatura do método e eles
 * obrigatoriamente terão que ser implementados na classe filha (a classe que herda), já os métodos que
 * não forem assinados como abstract devem ter corpo e podem ou não ser sobrescritos na classe filha.
 */

public abstract class Animal {

    private String nome;

    Animal(String name) {
        this.nome = name;
    }

    abstract public void raca();

    public void sleep() {
        System.out.println("O grande Animal " + this.nome + " esta dormindo...");
    }

    public void sound(){
        System.out.println(" O Animal " + this.nome + " gerou um grande barulho!!!");
    }

    public String getNome() {
        return nome;
    }

}
