package com.matheus.descontos.singleton;

/**
 * Padrão Singleton.
 * Garante uma única instância de configuração global compartilhada
 * por toda a aplicação, com o construtor privado impedindo o uso de "new".
 */
public class ConfiguracaoSistema {

    private static ConfiguracaoSistema instancia;

    private final double taxaImposto;

    private ConfiguracaoSistema() {
        this.taxaImposto = 0.05;
    }

    public static ConfiguracaoSistema getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public double getTaxaImposto() {
        return taxaImposto;
    }
}
