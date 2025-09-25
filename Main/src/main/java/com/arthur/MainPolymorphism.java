package com.arthur;

import com.arthur.polymorphismEx.Conta;
import com.arthur.polymorphismEx.ContaCorrente;

public class MainPolymorphism {

    public static void main(String[] args) {
        Conta cc = new ContaCorrente();
        cc.depositar(5000);
    }

}