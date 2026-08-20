package com.matheus.descontos.facade;

import com.matheus.descontos.model.Pedido;
import com.matheus.descontos.service.EstoqueService;
import com.matheus.descontos.service.PagamentoService;
import com.matheus.descontos.singleton.ConfiguracaoSistema;
import com.matheus.descontos.strategy.DescontoStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Padrão Facade.
 * Esconde do Controller a complexidade de orquestrar Estoque, Desconto (Strategy),
 * Imposto (Singleton) e Pagamento em uma única chamada simples.
 */
@Service
public class PedidoFacade {

    private final Map<String, DescontoStrategy> estrategias;
    private final EstoqueService estoqueService;
    private final PagamentoService pagamentoService;

    /**
     * O Spring injeta automaticamente TODOS os beans do tipo DescontoStrategy
     * neste Map, usando a chave definida em cada @Service("chave").
     */
    public PedidoFacade(Map<String, DescontoStrategy> estrategias,
                         EstoqueService estoqueService,
                         PagamentoService pagamentoService) {
        this.estrategias = estrategias;
        this.estoqueService = estoqueService;
        this.pagamentoService = pagamentoService;
    }

    public double finalizarPedido(Pedido pedido, String tipoDesconto) {
        estoqueService.reservar(pedido);

        DescontoStrategy estrategia = estrategias.getOrDefault(tipoDesconto, estrategias.get("padrao"));
        double valorComDesconto = estrategia.aplicar(pedido.getValorTotal());

        double taxaImposto = ConfiguracaoSistema.getInstance().getTaxaImposto();
        double valorFinal = valorComDesconto + (valorComDesconto * taxaImposto);

        pagamentoService.processar(pedido, valorFinal);

        return valorFinal;
    }
}
