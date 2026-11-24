package com.tdd.r01carrinho;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
public class CarrinhoTest {

    @Test
    public void givenCarrinhoVazioThenTotalZero(){
        Carrinho carrinho = new Carrinho();
        BigDecimal total = carrinho.total();
        Assertions.assertThat(total).isEqualByComparingTo("0.00");
    }

}
