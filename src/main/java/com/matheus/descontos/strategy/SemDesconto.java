package com.matheus.descontos.strategy;

import org.springframework.stereotype.Service;

/**
 * Estratégia padrão (fallback) quando nenhum tipo de desconto é informado.
 * Registrado no contexto do Spring com a chave "padrao".
 */
@Service("padrao")
public class SemDesconto implements DescontoStrategy {

    @Override
    public double aplicar(double valor) {
        return valor;
    }
}
