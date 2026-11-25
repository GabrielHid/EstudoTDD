package com.tdd.r01carrinho;

import java.math.BigDecimal;

public record Produto (String sku, String nome, BigDecimal precoUnitario) {}