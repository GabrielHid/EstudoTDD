package com.tdd.r01carrinho;

import java.math.BigDecimal;

public record DescontoFixo (BigDecimal valorMinimo, BigDecimal desconto) implements Promocao {}
