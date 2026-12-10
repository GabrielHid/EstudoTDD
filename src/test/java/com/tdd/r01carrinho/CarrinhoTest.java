package com.tdd.r01carrinho;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CarrinhoTest {

    private final Carrinho carrinho = new Carrinho();

    private static Produto produto(String sku, String preco){
        return new Produto(sku, "Produto " + sku, new BigDecimal(preco));
    }

    private static DescontoFixo descontoFixo(String valorMinimo, String desconto){
        return new DescontoFixo(new BigDecimal(valorMinimo), new BigDecimal(desconto));
    }

    @Test
    void carrinhoVazioTemTotalZero(){
        BigDecimal total = carrinho.total();
        assertThat(total).isEqualByComparingTo("0.00");
    }

    @Test
    void produtoComQuantidadeUmTemTotalIgualAoPreco(){
        Produto produto = produto("PRDTST-001", "10.50");

        carrinho.adicionarProduto(produto, 1);

        assertThat(carrinho.total()).isEqualByComparingTo("10.50");
    }

    @Test
    void  produtoComQuantidadeTresTemTotalIgualAoPrecoVezesTres(){
        Produto produto = produto("PRDTST-002", "13.25");

        carrinho.adicionarProduto(produto, 3);

        assertThat(carrinho.total()).isEqualByComparingTo("39.75");
    }

    @Test
    void doisProdutosDiferentesTemTotalSomado(){
        Produto produto = produto("PRDTST-003", "54.33");
        Produto produto2 = produto("PRDTST-004", "99.00");

        carrinho.adicionarProduto(produto, 1);
        carrinho.adicionarProduto(produto2, 1);

        assertThat(carrinho.total()).isEqualByComparingTo("153.33");
    }

    @Test
    void doisSkusIguaisSomaAQuantidadeDoProduto(){
        Produto produto = produto("PRDTST-003", "54.33");
        Produto produto2  = produto("PRDTST-003", "54.33");

        carrinho.adicionarProduto(produto, 2);
        carrinho.adicionarProduto(produto2, 3);

        assertThat(carrinho.total()).isEqualByComparingTo("271.65");
    }

    @Test
    void quantidadeZeroLancaExcecao(){
        Produto produto = produto("PRDTST", "10.25");

        assertThatThrownBy(() -> carrinho.adicionarProduto(produto, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");
    }

    @Test
    void quantidadeNegativaLancaExcecao(){
        Produto produto = produto("PRDTST-001", "10.25");

        assertThatThrownBy(() -> carrinho.adicionarProduto(produto, -3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Quantidade deve ser maior que zero");
    }

    @Test
    void removerUmProdutoDoCarrinhoRetiraTodasAsQuantidades(){
        Produto removido = produto("PRDTST-001", "20.00");
        Produto mantido = produto("PRDTST-002", "25.00");

        carrinho.adicionarProduto(removido, 3);
        carrinho.adicionarProduto(mantido, 2);

        carrinho.removerProduto(removido.sku());
        assertThat(carrinho.total()).isEqualByComparingTo("50.00");
    }

    @Test
    void removerProdutoQueNaoEstaNoCarrinhoLancaExcecao(){
        Produto produto = produto("PRDTST-001", "20.00");

        carrinho.adicionarProduto(produto, 3);

        assertThatThrownBy(() -> carrinho.removerProduto("inexistente"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Produto não existe no carrinho");
    }

    @Test
    void leveTresPagueDoisComDuasUnidadesNaoAplicaDesconto(){
        Promocao promocao = new LeveXPagueY("PRDTST-001", 3, 2);
        Carrinho carrinho = new Carrinho(List.of(promocao));

        carrinho.adicionarProduto(produto("PRDTST-001", "20.00"), 2);

        assertThat(carrinho.total()).isEqualByComparingTo("40.00");
    }

    @Test
    void leveTresPagueDoisComQuatroUnidadesDe5ReaisResultaNoTotalDe15Reais(){
        Promocao promocao = new  LeveXPagueY("PRDTST-001", 3, 2);
        Carrinho carrinho = new Carrinho(List.of(promocao));

        carrinho.adicionarProduto(produto("PRDTST-001", "5.00"), 4);

        assertThat(carrinho.total()).isEqualByComparingTo("15.00");
    }

    @Test
    void leveTresPagueDoisCom7UnidadesDe2ReaisResultaNoTotalDe10Reais(){
        Promocao promocao = new  LeveXPagueY("PRDTST-001", 3, 2);
        Carrinho carrinho = new Carrinho(List.of(promocao));

        carrinho.adicionarProduto(produto("PRDTST-001", "2.00"), 7);

        assertThat(carrinho.total()).isEqualByComparingTo("10.00");
    }

    @Test
    void leveCincoPagueTresComCincoUnidadesDe10ReaisResultaNoTotalDe30Reais(){
        Promocao promocao = new  LeveXPagueY("PRDTST-001", 5, 3);
        Carrinho carrinho = new Carrinho(List.of(promocao));

        carrinho.adicionarProduto(produto("PRDTST-001", "10.00"), 5);

        assertThat(carrinho.total()).isEqualByComparingTo("30.00");
    }

    @Test
    void descontoDe10PorCentoEmUmSkuDe50ResultaEm45(){
        Promocao promocao = new DescontoPercentual("PRDTST-001", new BigDecimal("10.00"));
        Carrinho carrinho = new Carrinho(List.of(promocao));

        carrinho.adicionarProduto(produto("PRDTST-001", "50.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("45.00");
    }

    @Test
    void descontoDe10PorCentoE20PorCentoEmUmMesmoSkuAplica20(){
        DescontoPercentual descPercentual1 = new DescontoPercentual("PRDTST-001", new BigDecimal("10.00"));
        DescontoPercentual descPercentual2 = new  DescontoPercentual("PRDTST-001", new BigDecimal("20.00"));

        Carrinho carrinho = new Carrinho(List.of(descPercentual1, descPercentual2));
        carrinho.adicionarProduto(produto("PRDTST-001", "100.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("80.00");
    }

    @Test
    void descontoLeve3ePague2e50PorCentoNoMesmoSkuValeOMaiorDesconto(){
        DescontoPercentual descontoPercentual =  new DescontoPercentual("PRDTST-001", new BigDecimal("50.00"));
        LeveXPagueY leveXPagueY = new LeveXPagueY("PRDTST-001", 3, 2);

        Carrinho carrinho1 =  new Carrinho(List.of(descontoPercentual, leveXPagueY));
        carrinho1.adicionarProduto(produto("PRDTST-001", "10.00"), 3);

        assertThat(carrinho1.total()).isEqualByComparingTo("15.00");
    }

    @Test
    void carrinhoComSkuDe110SemDescontoAplicaDescontoFixoDe10Reais(){
        Carrinho carrinho = new Carrinho(List.of(descontoFixo("100.00", "10.00")));
        carrinho.adicionarProduto(produto("PRDTST-001", "110.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("100.00");
    }

    @Test
    void subtotalDe99e99CentavosNaoAplicaDescontoFixo(){
        Carrinho carrinho = new Carrinho(List.of(descontoFixo("100.00", "10.00")));
        carrinho.adicionarProduto(produto("PRDTST-001", "99.99"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("99.99");
    }

    @Test
    void subtotalDe100AplicaDescontoFixoResultandoNoTotalDe90Reais(){
        Carrinho carrinho = new Carrinho(List.of(descontoFixo("100.00", "10.00")));
        carrinho.adicionarProduto(produto("PRDTST-001", "100.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("90.00");
    }

    @Test
    void carrinhoComSkuDe120ReaisEDescontoPercentualDe50NaoAplicaDescontoFixo(){
        DescontoPercentual descontoPercentual =  new DescontoPercentual("PRDTST-001", new BigDecimal("50.00"));

        Carrinho carrinho = new Carrinho(List.of(descontoPercentual, descontoFixo("100.00", "10.00")));
        carrinho.adicionarProduto(produto("PRDTST-001", "120.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("60.00");
    }

    @Test
    void carrinhoComSkuDe5ReaisEDescontoFixoDe10ReaisResultaNoTotalDe0(){
        Carrinho carrinho = new Carrinho(List.of(descontoFixo("5.00", "10.00")));
        carrinho.adicionarProduto(produto("PRDTST-001", "5.00"), 1);

        assertThat(carrinho.total()).isEqualByComparingTo("0.00");
    }
}
