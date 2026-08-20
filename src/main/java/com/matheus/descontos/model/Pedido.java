package com.matheus.descontos.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

/**
 * Representa os dados de um pedido enviado pelo cliente da API.
 */
public class Pedido {

    @NotBlank(message = "O nome do cliente é obrigatório")
    private String cliente;

    @Positive(message = "O valor total deve ser maior que zero")
    private double valorTotal;

    public Pedido() {
    }

    public Pedido(String cliente, double valorTotal) {
        this.cliente = cliente;
        this.valorTotal = valorTotal;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
