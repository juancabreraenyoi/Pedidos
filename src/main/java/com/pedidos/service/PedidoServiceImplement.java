package com.pedidos.service;

import com.pedidos.dtos.ClienteDTO;
import com.pedidos.dtos.PedidoDTO;
import com.pedidos.entity.Pedido;
import com.pedidos.entity.PedidoRepository;
import com.pedidos.service.feign.ClienteFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoServiceImplement implements PedidoService{

    private final PedidoRepository pedidoRepository;
    private final ClienteFeignClient  clienteFeignClient;


    @Override
    public List<PedidoDTO> obtenerTodos() {
        return List.of();
    }

    @Override
    public PedidoDTO obtenerPorId(Long id) {
        return null;
    }

    @Override
    public List<PedidoDTO> obtenerPorClient(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::convertirPedidoDTO)
                .collect(Collectors.toList());
    }

    private PedidoDTO convertirPedidoDTO(Pedido pedido) {
      return  PedidoDTO.builder()
                .id(pedido.getId())
                .clienteId(pedido.getClienteId())
                .cliente(getCliente(pedido.getClienteId()))
                .fechaPedido(pedido.getFechaPedido())
                .total(pedido.getTotal())
                .precio(pedido.getPrecio())
                .descripcion(pedido.getDescripcion())
                .build();

    }

    private ClienteDTO getCliente(Long clienteId) {
        return clienteFeignClient.obtenerClientePorId(clienteId);
    }
}
