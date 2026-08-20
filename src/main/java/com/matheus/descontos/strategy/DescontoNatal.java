package com.matheus.descontos.strategy;

import org.springframework.stereotype.Service;

/**
 * Concede 10% de desconto sobre o valor do pedido.
 * Registrado no contexto do Spring com a chave "natal".
 */
@Service("natal")
public class DescontoNatal implements DescontoStrategy {

    private static final double PERCENTUAL_DESCONTO = 0.90;

    @Override
    public double aplicar(double valor) {
        return valor * PERCENTUAL_DESCONTO;
    }
}
