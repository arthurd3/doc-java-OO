package com.arthur;

import com.arthur.abstractEx.Animal;
import com.arthur.abstractEx.Dog;
import com.arthur.abstractEx.Dragon;

public class MainAbstract {

    /**
     * Nao e possivel instanciar Classes Abstratas.
     * Ex:
     * <blockquote><pre>
     *     Animal animal = new Animal();
     * </pre></blockquote><p>
     */

    public static void main(String[] args) {

        Animal dog = new Dog("Duke");
        dog.sleep();
        System.out.println(dog.getClass().getSimpleName());

        Animal dragon = new Dragon("Colossus");
        dragon.sleep();
        System.out.println(dragon.getClass().getSimpleName());

        System.out.println(dragon.getNome());

    }
}
