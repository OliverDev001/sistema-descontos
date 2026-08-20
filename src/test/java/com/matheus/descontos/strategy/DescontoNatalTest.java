package com.matheus.descontos.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoNatalTest {

    private final DescontoStrategy estrategia = new DescontoNatal();

    @Test
    void deveAplicarDezPorCentoDeDesconto() {
        double resultado = estrategia.aplicar(100.0);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    void deveRetornarZeroQuandoValorForZero() {
        double resultado = estrategia.aplicar(0.0);
        assertEquals(0.0, resultado, 0.001);
    }
}
