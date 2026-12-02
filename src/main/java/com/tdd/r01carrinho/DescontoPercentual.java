package com.tdd.r01carrinho;

import java.math.BigDecimal;

public record DescontoPercentual(String sku, BigDecimal percentual) implements Promocao {}
