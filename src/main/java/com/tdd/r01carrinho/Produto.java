package com.tdd.r01carrinho;

import java.math.BigDecimal;

public class Produto {

    private String sku;
    private String nome;
    private BigDecimal precoUnitario;

    public Produto(String sku, String nome, BigDecimal precoUnitario) {
        this.sku = sku;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public String getSku() {
        return sku;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

}
