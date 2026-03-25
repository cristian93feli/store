package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class SaleDTO implements Serializable {

    private Long id;
    private Date fecha_venta;

    private double subtotal_venta;
    private double total_venta;
    private Long clientId;
    private boolean aplica_descuento_mes;

    private int porcentaje_descuento_Mes;

    private double valor_descuento_mes;

    private boolean aplica_descuento_juego;

    private int porcentaje_descuento_juego;

    private double valor_descuento_juego;


    private List<DetailSaleDTO> detail_sale;
}
