package com.dobasicoaoavancado.mspedidos.service;

import com.dobasicoaoavancado.mspedidos.client.ProdutoClient;
import com.dobasicoaoavancado.mspedidos.dto.ProdutoResponse;
import com.dobasicoaoavancado.mspedidos.entity.Pedido;
import com.dobasicoaoavancado.mspedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoClient produtoClient;

    public PedidoService(PedidoRepository pedidoRepository, ProdutoClient produtoClient) {
        this.pedidoRepository = pedidoRepository;
        this.produtoClient = produtoClient;
    }

    public Pedido criarPedido(Long produtoId, Integer quantidade){
        ProdutoResponse produtoResponse = produtoClient.buscarPorId(produtoId);
        Pedido pedido = new Pedido();
        pedido.setProdutoId(produtoId);
        pedido.setQuantidade(quantidade);
        pedido.setValorTotal(produtoResponse.preco().multiply(new BigDecimal(quantidade)));
        return pedidoRepository.save(pedido);
    }
}
