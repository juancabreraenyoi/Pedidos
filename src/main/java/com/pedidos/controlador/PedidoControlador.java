package com.pedidos.controlador;

import com.pedidos.dtos.PedidoDTO;
import com.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/pedido")
public class PedidoControlador {

    private final PedidoService pedidoService;


    @GetMapping("/todos")
    public List<PedidoDTO> todos(){
        return pedidoService.obtenerTodos();
    }

    @GetMapping("cliente/{clienteId}")
    public List<PedidoDTO> obtenerPorClient(@PathVariable Long clienteId){
        return pedidoService.obtenerPorClient(clienteId);
    }


}
