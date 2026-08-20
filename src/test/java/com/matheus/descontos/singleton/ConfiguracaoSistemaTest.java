package com.matheus.descontos.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class ConfiguracaoSistemaTest {

    @Test
    void deveSempreRetornarAMesmaInstancia() {
        ConfiguracaoSistema instancia1 = ConfiguracaoSistema.getInstance();
        ConfiguracaoSistema instancia2 = ConfiguracaoSistema.getInstance();

        assertSame(instancia1, instancia2, "As duas variáveis deveriam apontar para o mesmo objeto");
    }
}
