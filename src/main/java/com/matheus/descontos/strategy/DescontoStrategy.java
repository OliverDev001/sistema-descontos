package com.matheus.descontos.strategy;

/**
 * Padrão Strategy.
 * Define o contrato comum para as diferentes regras de desconto.
 * Cada implementação concreta representa uma "logica" de cálculo diferente.
 */
public interface DescontoStrategy {

    double aplicar(double valor);
}
