package com.pedidos.service.feign;

import com.pedidos.dtos.ClienteDTO;
import com.pedidos.service.feign.fallback.ClientFeignClientFallBack;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cliente-service",fallback = ClientFeignClientFallBack.class)
public interface ClienteFeignClient {

        @GetMapping("api/cliente/{id}")
        ClienteDTO obtenerClientePorId(@PathVariable Long id);

}
