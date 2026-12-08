package com.tdd.r01carrinho;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Carrinho {

    private final Map<Produto, Integer> produtos = new HashMap<>();
    private final List<Promocao> promocoes;

    public Carrinho() {
            this(List.of());
    }

    public Carrinho(List<Promocao> promocoes) {
        this.promocoes = List.copyOf(promocoes);
    }

    public BigDecimal total(){
        BigDecimal total = new BigDecimal("0.00");

        for(Map.Entry<Produto, Integer> item : produtos.entrySet()){
            BigDecimal subtotal =  calculaSubtotal(item.getKey(), item.getValue());
            total = total.add(subtotal);
        }

        return total;
    }

    public void adicionarProduto(Produto produto, int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        produtos.merge(produto, quantidade, Integer::sum);
    }

    public void removerProduto(String sku){
        boolean removeu = produtos.keySet().removeIf(produto -> produto.sku().equals(sku));

        if(!removeu){
            throw new IllegalArgumentException("Produto não existe no carrinho");
        }
    }

    private BigDecimal calculaSubtotal(Produto produto, int quantidade){
        BigDecimal preco = produto.precoUnitario();
        BigDecimal subtotal = preco.multiply(BigDecimal.valueOf(quantidade));
        BigDecimal menorSubtotal = subtotal;

        for(Promocao promocao : promocoes){
            switch (promocao){
                case LeveXPagueY(String sku, int leve, int pague) when sku.equals(produto.sku()) -> {
                    int grupos = quantidade / leve;
                    int gratisPorGrupo = leve - pague;
                    int unidadesCobradas = quantidade - grupos * gratisPorGrupo;

                    BigDecimal subTotalComDesconto = preco.multiply(BigDecimal.valueOf(unidadesCobradas));
                    if(subTotalComDesconto.compareTo(menorSubtotal) < 0){
                        menorSubtotal = subTotalComDesconto;
                    }
                }
                case LeveXPagueY ignorada -> { }
                case DescontoPercentual(String sku, BigDecimal percentual) when sku.equals(produto.sku()) -> {
                    BigDecimal percentualDecimal = percentual.divide(new BigDecimal("100.00"));
                    BigDecimal subtotalComDesconto = subtotal.subtract(subtotal.multiply(percentualDecimal));

                    if(subtotalComDesconto.compareTo(menorSubtotal) < 0){
                        menorSubtotal = subtotalComDesconto;
                    }
                }
                case DescontoPercentual ignorada -> { }
            }
        }

        return menorSubtotal;
    }
}
