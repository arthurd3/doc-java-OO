package com.documentation.interfaceEx;

import java.util.List;

/**
 * Uma Interface e um Contrato.
 * Aonde todos que implementam tem obrigatoriamente que seguir
 * exatamente oque a Interface manda!
 */

public interface IConta {
    /** Interfaces nao possuem atributos e suportam Heranca multipla. */
    void sacar(double valor);
    void depositar(double valor);
    double getSaldo();
    List<String> getHistorico();

}

