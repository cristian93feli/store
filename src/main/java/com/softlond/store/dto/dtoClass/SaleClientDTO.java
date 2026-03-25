package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class SaleClientDTO implements Serializable {
    private Long id_venta;
    private String nombre_cliente;

    private Long documento;

    private Date fecha_venta;

    private double total_venta;


}
