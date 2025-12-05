package com.dobasicoaoavancado.mspedidos.repository;

import com.dobasicoaoavancado.mspedidos.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
