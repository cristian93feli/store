package com.softlond.store.service.contracts;

import com.softlond.store.dto.dtoClass.DetailSaleDTO;
import com.softlond.store.dto.dtoClass.SaleDTO;
import com.softlond.store.dto.dtoClass.SaleClientDTO;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.List;

public interface ISaleService {

    public ResponseEntity<SaleDTO> CreateSale(SaleDTO saleDTO);

    public List<DetailSaleDTO> totaPrecioProducto(List<DetailSaleDTO> listaDetalle);

    public double subTotalVenta(List<DetailSaleDTO> listaDetalle);

    public ResponseEntity<List<SaleClientDTO>>  listaPorFecha(Date fecha_inicial
    , Date fecha_final);

    public  ResponseEntity<List<SaleClientDTO>> saleForName(String nombre);

    public ResponseEntity<List<SaleClientDTO>>  saleForDateAndName(String nombre,
                                                                   Date fecha_inicial, Date fecha_final);

    public ResponseEntity<Object> discountPlay(int  opcionjuego);
}
