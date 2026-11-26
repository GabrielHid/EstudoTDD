package com.tdd.r01carrinho;

import java.math.BigDecimal;

public record Produto (String sku, String nome, BigDecimal precoUnitario) {

    public Produto{
        if(precoUnitario.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
    }

}