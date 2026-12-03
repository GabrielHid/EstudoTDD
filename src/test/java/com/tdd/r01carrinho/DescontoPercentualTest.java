package com.tdd.r01carrinho;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DescontoPercentualTest {

    @Test
    void percentualDeDescontoNegativaRetornaExcecao(){
        assertThatThrownBy(() -> new DescontoPercentual("PRDTST-001", new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("O percentual precisa ser maior ou igual a zero");
    }

}
