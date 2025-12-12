package com.pedidos.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteDTO {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;

}
