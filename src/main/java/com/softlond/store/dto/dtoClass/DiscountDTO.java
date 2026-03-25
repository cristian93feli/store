package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;

@Data
public class DiscountDTO implements Serializable {

    private Long id;
    private String nombre;
    private String valor;
}
