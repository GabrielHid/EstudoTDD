package com.tdd.r01carrinho;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

class DescontoPercentualTest {

    @Test
    void percentualDeDescontoNegativaRetornaExcecao(){
        assertThatThrownBy(() -> new DescontoPercentual("PRDTST-001", new BigDecimal("-1")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("O percentual precisa ser maior ou igual a zero");
    }

    @Test
    void percentualDeDescontoMaiorQue100RetornaExcecao(){
        assertThatThrownBy(() -> new DescontoPercentual("PRDTST-001", new BigDecimal("101")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("O percentual não pode ser maior que cem");
    }

    @Test
    void percentualDeDesconto0Aceito(){
        assertThatCode(() -> new DescontoPercentual("PRDTST-001", BigDecimal.ZERO))
                .doesNotThrowAnyException();
    }

    @Test
    void percentualDeDesconto100Aceito(){
        assertThatCode(() -> new DescontoPercentual("PRDTST-001", new BigDecimal("100")))
                .doesNotThrowAnyException();
    }
}
