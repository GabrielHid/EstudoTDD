package com.tdd.r01carrinho;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
            BigDecimal subtotal =  item.getKey()
                                            .precoUnitario()
                                            .multiply(BigDecimal.valueOf(unidadesCobradas(item.getKey(), item.getValue())));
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

    private int unidadesCobradas(Produto produto, int quantidade){
        for(Promocao promocao : promocoes){
            switch (promocao){
                case LeveXPagueY(String sku, int leve, int pague) when sku.equals(produto.sku()) -> {
                    int grupos = quantidade / leve;
                    int gratisPorGrupo = leve - pague;
                    return quantidade - grupos * gratisPorGrupo;
                }
                case LeveXPagueY ignorada -> { }
            }
        }

        return quantidade;
    }
}
