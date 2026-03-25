package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;

@Data
public class ClienteDTO implements Serializable {
    private Long id;
    private String Nombre;
    private String documento;
}
