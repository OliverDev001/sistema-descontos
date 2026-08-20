package com.matheus.descontos.controller;

import com.matheus.descontos.facade.PedidoFacade;
import com.matheus.descontos.model.Pedido;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoFacade pedidoFacade;

    public PedidoController(PedidoFacade pedidoFacade) {
        this.pedidoFacade = pedidoFacade;
    }

    /**
     * Exemplo de chamada:
     * POST http://localhost:8080/pedidos?desconto=blackfriday
     * Body (JSON): { "cliente": "Matheus", "valorTotal": 200.00 }
     */
    @PostMapping
    public ResponseEntity<Double> finalizar(
            @Valid @RequestBody Pedido pedido,
            @RequestParam(defaultValue = "padrao") String desconto) {

        double valorFinal = pedidoFacade.finalizarPedido(pedido, desconto);
        return ResponseEntity.ok(valorFinal);
    }
}
