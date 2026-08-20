package com.matheus.descontos.service;

import com.matheus.descontos.model.Pedido;
import org.springframework.stereotype.Service;

/**
 * Simula o processamento do pagamento do pedido já com o desconto aplicado.
 */
@Service
public class PagamentoService {

    public void processar(Pedido pedido, double valorComDesconto) {
        System.out.printf("[Pagamento] Cobrando R$ %.2f de %s...%n", valorComDesconto, pedido.getCliente());
    }
}
