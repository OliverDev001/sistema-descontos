package com.matheus.descontos.strategy;

import org.springframework.stereotype.Service;

/**
 * Concede 30% de desconto sobre o valor do pedido.
 * Registrado no contexto do Spring com a chave "blackfriday".
 */
@Service("blackfriday")
public class DescontoBlackFriday implements DescontoStrategy {

    private static final double PERCENTUAL_DESCONTO = 0.70;

    @Override
    public double aplicar(double valor) {
        return valor * PERCENTUAL_DESCONTO;
    }
}
