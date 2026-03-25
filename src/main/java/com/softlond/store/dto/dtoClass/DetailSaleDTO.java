package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;

@Data
public class DetailSaleDTO implements Serializable {
    private Long id;
    private Long cantidad;
    private Long productId;
    private double total_precio_producto;
    private Long saleId;
}
