package com.documentation.abstractClassEx;

/**
 * Nao e preciso implicitamente declarar o atributo name , pois
 * A abstracao de Animal ja traz automaticamente esse atributo.
 */

public class Dog extends Animal {

    /**
     * super(name) Leva diretamente ao atributo animal
     */
    public Dog(String name) {
        super(name);
    }

    @Override
    public void raca() {
        System.out.println("Labrador");
    }

    /**
     * {@link Override} e utilizado para sobrescrever algum metodo ja existente. Como por exemplo
     * o sleep() da classe Animal.
     * Nao sendo necessario , apenas caso nao veja necessidades ou utilidades !
     */

    @Override
    public void sleep() {
        System.out.println( super.getNome() + " o grande Cachorro esta dormindo...");
    }

}
