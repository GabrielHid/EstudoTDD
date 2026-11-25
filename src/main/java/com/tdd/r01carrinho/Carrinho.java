package com.tdd.r01carrinho;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {

    HashMap<Produto, Integer> produtos = new HashMap<>();

    public BigDecimal total(){
        BigDecimal total = new BigDecimal("0.00");
        if(produtos.isEmpty())
            return total;

        for(Map.Entry<Produto, Integer> produto : produtos.entrySet()){
            BigDecimal subtotal =  produto.getKey()
                                            .getPrecoUnitario()
                                            .multiply(BigDecimal.valueOf(produto.getValue()));
            total = total.add(subtotal);
        }

        return total;
    }

    public void adicionarProduto(Produto produto, int quantidade){
        this.produtos.put(produto, quantidade);
    }
}