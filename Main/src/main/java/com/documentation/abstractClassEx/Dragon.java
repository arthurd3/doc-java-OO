package com.documentation.abstractClassEx;

public class Dragon extends Animal {

    /**
     * Nesse caso apenas extendi da classe Animal.
     * Irei utilizar todos os metodos e atributos ja pre estabelecidos
     * pela classe Abstrata Animal
     */

    public Dragon(String name) {
        super(name);
    }

    @Override
    public void raca() {
        System.out.println("Raca dos dragoes de fogo");
    }
}
