package com.documentation;

import com.documentation.polymorphismEx.Conta;
import com.documentation.polymorphismEx.ContaCorrente;

public class MainPolymorphism {

    public static void main(String[] args) {
        Conta cc = new ContaCorrente();
        cc.depositar(5000);
    }

}