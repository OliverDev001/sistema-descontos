package com.matheus.descontos.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoBlackFridayTest {

    private final DescontoStrategy estrategia = new DescontoBlackFriday();

    @Test
    void deveAplicarTrintaPorCentoDeDesconto() {
        double resultado = estrategia.aplicar(100.0);
        assertEquals(70.0, resultado, 0.001);
    }
}
