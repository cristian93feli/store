package com.softlond.store.service.implementations;

import com.softlond.store.dto.dtoClass.*;
import com.softlond.store.dto.dtoConverter.DetailSaleDTOConverter;
import com.softlond.store.dto.dtoConverter.SaleDTOConverter;
import com.softlond.store.dto.dtoConverter.SaleForDateDTOCoinverter;
import com.softlond.store.entities.DetailSale;
import com.softlond.store.entities.Sale;
import com.softlond.store.repository.contracts.IDetailSaleRepository;
import com.softlond.store.repository.contracts.ISaleRepository;
import com.softlond.store.service.contracts.IDiscountService;
import com.softlond.store.service.contracts.IProductService;
import com.softlond.store.service.contracts.ISaleService;
import org.modelmapper.internal.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaleService implements ISaleService {
    @Autowired
    private ISaleRepository iSaleRepository;
    @Autowired
    private SaleDTOConverter saleDTOConverter;

    @Autowired
    private DetailSaleDTOConverter detailSaleDTOConverter;

    @Autowired
    private IDetailSaleRepository iDetailSaleRepository;

    @Autowired
    private IProductService iProductService;

    @Autowired
    private SaleForDateDTOCoinverter saleForDateDTOCoinverter;

    @Autowired
    private IDiscountService iDiscountService;

    private boolean porcentajeDescuentoJuego;

    private int numeroIntentos = 0;
    @Override
    public ResponseEntity<SaleDTO> CreateSale(SaleDTO saleDTO) {
        List<DetailSaleDTO> det = new ArrayList<>();



        //asigno la fecha de hoy y la seteo a la venta realizada
        Date fechaHoy = new Date();
        saleDTO.setFecha_venta(fechaHoy);

        //calcular el valor de los precios de los productos del detalle
        saleDTO.setDetail_sale(totaPrecioProducto(saleDTO.getDetail_sale()));

        //Calcula el subTotal de venta, recorriendo los valores totales de los productos
        saleDTO.setSubtotal_venta(subTotalVenta(saleDTO.getDetail_sale()));

    /*metodo encargado de consultar si el cliente tiene descuento por ser cliente fiel (descuento
    por compras superiores a 1 millon en un periodo no0 mayor a un mes)*/
        int porcentajeDescuentoClienteFiel = porcentajeDescuentoClienteFiel();
        saleDTO.setPorcentaje_descuento_Mes(porcentajeDescuentoClienteFiel);
        if(porcentajeDescuentoClienteFiel > 0){
            saleDTO.setValor_descuento_mes(calcularValorDescuento(saleDTO.getSubtotal_venta() , porcentajeDescuentoClienteFiel));
            saleDTO.setTotal_venta(saleDTO.getSubtotal_venta()-saleDTO.getValor_descuento_mes());
            saleDTO.setAplica_descuento_mes(true);
        }else{
            saleDTO.setTotal_venta(saleDTO.getSubtotal_venta());

        }

        if(porcentajeDescuentoJuego){
            saleDTO.setPorcentaje_descuento_juego(porcentajeDescuentoJuego());
            saleDTO.setValor_descuento_juego(calcularValorDescuento(saleDTO.getTotal_venta() ,
                    saleDTO.getPorcentaje_descuento_juego()));
            saleDTO.setTotal_venta(saleDTO.getTotal_venta()-saleDTO.getValor_descuento_juego());
            saleDTO.setAplica_descuento_juego(true);
            porcentajeDescuentoJuego = false;
        }

        //guardo la venta sola sin el detalle
        SaleDTO sale = saleDTOConverter.convertToDTO(iSaleRepository.save(saleDTOConverter.
                        convertToEntity(saleDTO)));

        //extraigo el id de la venta y lo asigno a cada uno de los elementos de la lista del detalle
        saleDTO.getDetail_sale().forEach(detailSaleDTO -> {
            detailSaleDTO.setSaleId(sale.getId());
        });



        //hago el recorrido del objeto venta y despues recorro la lista de detalle en la cual, realizo
        //el guardado de cada uno de los detalles de la venta
        saleDTO.getDetail_sale().forEach(detailSaleDTO -> {
            DetailSale detailSaleEntity = detailSaleDTOConverter.convertToEntity(detailSaleDTO);

    //al realizar el recorrido de la lista detalle desde el dto debo convertir primero en entity para ralizar
            // el guardado de manera correcta, convierto primero a entity y despues convierto de nuevo
            //a dto para almacenar la lista en el objeto del recorrido inicial
            det.add(detailSaleDTOConverter.convertToDTO(iDetailSaleRepository.save(detailSaleEntity)));

        });
        //realizo la insercion de la lista de detalles guardados, en la venta guardada y asi poder retornar
        // todos los valors que se guardaron
        sale.setDetail_sale(det);



        return new ResponseEntity<SaleDTO>(sale, HttpStatus.OK);
    }


    public void calcularTotalVenta(){

    }
    @Override
    public List<DetailSaleDTO> totaPrecioProducto(List<DetailSaleDTO> listaDetalle) {

        listaDetalle.forEach(detailSaleDTO -> {
            ResponseEntity<ProductDTO> response = iProductService.getById(detailSaleDTO.getProductId());
            if (response.getStatusCode() == HttpStatus.OK) {
                ProductDTO productDTO = response.getBody();
                detailSaleDTO.setTotal_precio_producto(productDTO.getPrice()*detailSaleDTO.getCantidad());

            } else {
                // mostrar excepcion de que no existe el id del producto ingresado
            }

        });

        return listaDetalle;

    }

    @Override
    public double subTotalVenta(List<DetailSaleDTO> listaDetalle) {

        double subtotalVenta = 0;
            for (DetailSaleDTO detailSaleDTO : listaDetalle) {
                subtotalVenta = detailSaleDTO.getTotal_precio_producto() + subtotalVenta;

            }
        return subtotalVenta;
    }

    @Override
    public ResponseEntity<List<SaleClientDTO>> listaPorFecha(Date fecha_inicial, Date fecha_final) {
        List<SaleClientDTO> sale = iSaleRepository.SaleForDate(fecha_inicial,fecha_final ).stream()
                .map(saleForDateDTOCoinverter::convertToDTO)
                .collect(Collectors.toList());


       return new ResponseEntity<List<SaleClientDTO>>(sale, HttpStatus.OK);
    }

    @Override
    public  ResponseEntity<List<SaleClientDTO>>   saleForName(String name) {

        List<SaleClientDTO> sale = iSaleRepository.saleForName(name).stream()
                .map(saleForDateDTOCoinverter::convertToDTO)
                .collect(Collectors.toList());


        return new ResponseEntity<List<SaleClientDTO>>(sale , HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<SaleClientDTO>>  saleForDateAndName(String nombre,
                                                                   Date fecha_inicial, Date fecha_final) {
        List<SaleClientDTO> sale = iSaleRepository.saleForDateAndName(nombre, fecha_inicial, fecha_final).stream()
                .map(saleForDateDTOCoinverter::convertToDTO)
                .collect(Collectors.toList());

        return new ResponseEntity<List<SaleClientDTO>>(sale, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Object> discountPlay(int  opcionjuego) {
        switch (opcionjuego){
            case 1:
                porcentajeDescuentoJuego = true;
                numeroIntentos = 0;
                return new ResponseEntity<Object>(porcentajeDescuentoJuego
                        , HttpStatus.OK);
            case 2:
                if(numeroIntentos == 2){
                    porcentajeDescuentoJuego = false;
                    numeroIntentos = 0;
                    return new ResponseEntity<>(porcentajeDescuentoJuego,HttpStatus.OK);
                }else {
                    ++numeroIntentos;
                    return new ResponseEntity<>("Vuelve a intenarlo", HttpStatus.OK);

                }
            case 3:
                porcentajeDescuentoJuego = false;
                numeroIntentos = 0;
                return new ResponseEntity<>(porcentajeDescuentoJuego,HttpStatus.OK);
            default:
                return new ResponseEntity<>(false,HttpStatus.OK);
        }

    }


    public int porcentajeDescuentoClienteFiel() {
        //realizo consulta, si trae datos es porque realizo comprar en un lapso menor a 30 dias
        // superiores a 1 millon aplica descueto por cliente fiel
        List<Sale> listaVenta = iSaleRepository.saleLoyalClient();
        if (!listaVenta.isEmpty()) {
            Object porcentajeDescuento = iDiscountService.DiscountByName("Descuento Porcentaje Cliente Fiel");
            if (porcentajeDescuento != null) {

                return Integer.parseInt(String.valueOf(porcentajeDescuento));


            }

        }
        return 0;
    }

    public int porcentajeDescuentoJuego(){
        Object porcentajeDescuento = iDiscountService.DiscountByName("Descuento Porcentaje Por juego");
        return Integer.parseInt(String.valueOf(porcentajeDescuento));
    }

    public double calcularValorDescuento(double subtotalVenta, int porcentajeDescuento){

        return porcentajeDescuento * subtotalVenta / 100;
    }
}
