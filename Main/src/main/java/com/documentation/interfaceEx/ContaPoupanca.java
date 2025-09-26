package com.documentation.interfaceEx;

import java.util.List;

public class ContaPoupanca implements IConta {

    /** Pode implementar de qualquer forma , mas e obrigado a seguir a BASE da Interface. */
    @Override
    public void sacar(double valor) {
        //.....
    }

    /** Pode implementar de qualquer forma , mas e obrigado a seguir a BASE da Interface. */
    @Override
    public void depositar(double valor) {
        //.....
    }

    /** Pode implementar de qualquer forma , mas e obrigado a seguir a BASE da Interface. */
    @Override
    public double getSaldo() {
        return 0;
    }

    /** Pode implementar de qualquer forma , mas e obrigado a seguir a BASE da Interface. */
    @Override
    public List<String> getHistorico() {
        return List.of();
    }

}
