package com.tdd.r01carrinho;

import java.math.BigDecimal;

public record DescontoPercentual(String sku, BigDecimal percentual) implements Promocao {

    public DescontoPercentual{
        if(percentual.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("O percentual precisa ser maior ou igual a zero");
        }

        if(percentual.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("O percentual não pode ser maior que cem");
        }
    }

}
