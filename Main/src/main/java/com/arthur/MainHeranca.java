package com.arthur;

import com.arthur.herancaEx.Conta;
import com.arthur.herancaEx.ContaCorrente;
import com.arthur.herancaEx.ContaPoupanca;

/**
 * E possivel instanciar Classes Pai.
 * Ex:
 * <blockquote><pre>
 *     Conta c1 = new Conta();
 * </pre></blockquote><p>
 */

public class MainHeranca {

    public static void main(String[] args) {
        Conta c1 = new ContaCorrente();
        Conta c2 = new ContaPoupanca();
        Conta c3 = new Conta();

        c1.sacar(100);
        c2.sacar(200);
        c3.sacar(300);

        c1.depositar(-500);
        c2.depositar(500);
        c3.depositar(500);

    }

}
