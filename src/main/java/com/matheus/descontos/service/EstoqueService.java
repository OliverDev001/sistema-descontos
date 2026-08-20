package com.matheus.descontos.service;

import com.matheus.descontos.model.Pedido;
import org.springframework.stereotype.Service;

/**
 * Simula a reserva de itens em estoque para o pedido.
 * Em um projeto real, aqui entraria a integração com banco de dados.
 */
@Service
public class EstoqueService {

    public void reservar(Pedido pedido) {
        System.out.printf("[Estoque] Reservando itens do pedido de %s...%n", pedido.getCliente());
    }
}
