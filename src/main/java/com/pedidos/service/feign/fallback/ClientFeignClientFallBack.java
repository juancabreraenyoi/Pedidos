package com.pedidos.service.feign.fallback;

import com.pedidos.dtos.ClienteDTO;
import com.pedidos.service.feign.ClienteFeignClient;

public class ClientFeignClientFallBack implements ClienteFeignClient {

    @Override
    public ClienteDTO obtenerClientePorId(Long id) {
        return ClienteDTO.builder()
                .id(id)
                .nombre("CLiente no disponible")
                .apellido("Pedidos")
                .email("Pedidos@Pedidos")
                .direccion("Pedidos")
                .telefono("0")
                .build();
    }

}
