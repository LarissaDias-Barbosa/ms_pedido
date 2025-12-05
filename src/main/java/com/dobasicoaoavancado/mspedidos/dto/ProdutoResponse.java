package com.dobasicoaoavancado.mspedidos.dto;

import java.math.BigDecimal;

public record ProdutoResponse(Long id, String nome, BigDecimal preco) {
}
