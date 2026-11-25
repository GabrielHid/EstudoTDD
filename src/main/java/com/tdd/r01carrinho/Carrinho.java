package com.tdd.r01carrinho;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {

    private final Map<Produto, Integer> produtos = new HashMap<>();

    public BigDecimal total(){
        BigDecimal total = new BigDecimal("0.00");

        for(Map.Entry<Produto, Integer> item : produtos.entrySet()){
            BigDecimal subtotal =  item.getKey()
                                            .precoUnitario()
                                            .multiply(BigDecimal.valueOf(item.getValue()));
            total = total.add(subtotal);
        }

        return total;
    }

    public void adicionarProduto(Produto produto, int quantidade){
        if(this.produtos.containsKey(produto)){
            this.produtos.put(produto, this.produtos.get(produto) + quantidade);
        }else{
            this.produtos.put(produto, quantidade);
        }
    }
}