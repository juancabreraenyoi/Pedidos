package com.pedidos.dtos;

import com.pedidos.enums.EstadoPedido;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PedidoDTO {

    private Long id;
    private Long clienteId;
    private ClienteDTO cliente;
    private String descripcion;
    private BigDecimal total;
    private BigDecimal precio;
    private EstadoPedido  estado;
    private LocalDateTime fechaPedido;


}
