package com.matheus.descontos.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SemDescontoTest {

    private final DescontoStrategy estrategia = new SemDesconto();

    @Test
    void naoDeveAlterarOValorOriginal() {
        double resultado = estrategia.aplicar(150.0);
        assertEquals(150.0, resultado, 0.001);
    }
}
