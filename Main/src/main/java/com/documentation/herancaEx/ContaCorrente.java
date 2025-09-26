package com.documentation.herancaEx;

/**
 * Filhos da classe Conta extendendo e adquirindo todos os metodos
 */
public class ContaCorrente extends Conta {

    /**
     * Pode-se utilizar a Annotation {@link Override} para sobrescrever
     * o metodo presente na classe pai. Seguindo apenas a mesma estrutura do
     * Corpo , alterando somente a funcionalidade.
     */
    @Override
    public void depositar(double valor) {
        if(valor < 0){
            System.out.println(".... Impossivel depositar");
        }
    }
}
