package com.documentation.herancaEx;

/**
 * Filhos da classe Conta extendendo e adquirindo todos os metodos
 */
public class ContaPoupanca extends Conta {

    /**
     * Pode-se utilizar a Annotation {@link Override} para sobrescrever
     * o metodo presente na classe pai. Seguindo apenas a mesma estrutura do
     * Corpo , alterando somente a funcionalidade.
     */
    @Override
    public void sacar(double valor) {
        System.out.println(".... Impossivel sacar");
    }

}
