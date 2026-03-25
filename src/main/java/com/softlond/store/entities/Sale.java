package com.softlond.store.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Date fecha_venta;

    private double subtotal_venta;

    private double total_venta;

    private boolean aplica_descuento_mes;

    private int porcentaje_descuento_Mes;

    private double valor_descuento_mes;

    private boolean aplica_descuento_juego;

    private int porcentaje_descuento_juego;

    private double valor_descuento_juego;


    @ManyToOne
    @JoinColumn(name ="client_id")
    private Client client;

  //  @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
   // private List<DetailSale> detail_sale = new ArrayList<>();

}
