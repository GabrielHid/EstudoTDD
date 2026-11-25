package com.tdd.r01carrinho;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;

public class CarrinhoTest {

    @Test
    void carrinhoVazioTemTotalZero(){
        Carrinho carrinho = new Carrinho();
        BigDecimal total = carrinho.total();
        Assertions.assertThat(total).isEqualByComparingTo("0.00");
    }

    @Test
    void produtoComQuantidadeUmTemTotalIgualAoPreco(){
        Produto produto = new Produto("PRDTST-001", "Produto Teste", new BigDecimal("10.50"));
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(produto, 1);
        Assertions.assertThat(carrinho.total()).isEqualByComparingTo("10.50");
    }

    @Test
    void  produtoComQuantidadeTresTemTotalIgualAoPrecoVezesTres(){
        Produto produto = new Produto("PRDTST-002", "Produto Teste2", new BigDecimal("13.25"));
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(produto, 3);
        Assertions.assertThat(carrinho.total()).isEqualByComparingTo("39.75");
    }

    @Test
    void doisProdutosDiferentesTemTotalSomado(){
        Produto produto = new Produto("PRDTST-003", "Produto Teste3", new BigDecimal("54.33"));
        Produto produto2 = new Produto("PRDTST-004", "Produto Teste4", new BigDecimal("99.00"));
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(produto, 1);
        carrinho.adicionarProduto(produto2, 1);
        Assertions.assertThat(carrinho.total()).isEqualByComparingTo("153.33");
    }

    @Test
    void doisSkusIguaisSomaAQuantidadeDoProduto(){
        Produto produto = new Produto("PRDTST-003", "Produto Teste3", new BigDecimal("54.33"));
        Produto produto2  = new Produto("PRDTST-003", "Produto Teste3", new BigDecimal("54.33"));
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(produto, 2);
        carrinho.adicionarProduto(produto2, 3);
        Assertions.assertThat(carrinho.total()).isEqualByComparingTo("271.65");
    }


}
