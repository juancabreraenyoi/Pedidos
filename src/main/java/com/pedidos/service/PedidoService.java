package com.pedidos.service;

import com.pedidos.dtos.PedidoDTO;

import java.util.List;

public interface PedidoService {

    List<PedidoDTO> obtenerTodos();

    PedidoDTO obtenerPorId(Long id);

    List<PedidoDTO> obtenerPorClient(Long clienteId);
}
