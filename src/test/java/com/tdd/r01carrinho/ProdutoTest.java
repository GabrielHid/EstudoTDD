package com.tdd.r01carrinho;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

public class ProdutoTest {

    @Test
    void precoNegativoLancaExcecao(){
        assertThatThrownBy(() -> new Produto("PRDTST-001", "Produto Teste", new BigDecimal("-10.20")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Preço não pode ser negativo");
    }

    @Test
    void precoZeroEAceito(){
        Produto produto = new Produto("PRDTST-001", "Produto Teste", new BigDecimal("0.00"));
        assertThat(produto.precoUnitario()).isEqualByComparingTo("0.00");
    }

}
