package com.softlond.store.controllers;

import com.softlond.store.dto.dtoClass.SaleDTO;
import com.softlond.store.dto.dtoClass.SaleClientDTO;
import com.softlond.store.service.contracts.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/sale")
public class SaleController {
    @Autowired
    private ISaleService iSaleService;



    @PostMapping("/create")
    private ResponseEntity<SaleDTO> createProduct(@RequestBody SaleDTO saleDTO) {
        return this.iSaleService.CreateSale(saleDTO);
    }

    @GetMapping
    private ResponseEntity<List<SaleClientDTO>> listaPorFecha(@RequestParam Date fecha_inicial, @RequestParam Date fecha_final) {

            return this.iSaleService.listaPorFecha(fecha_inicial , fecha_final);

    }

    @GetMapping("/listarPorNombre")
    private  ResponseEntity<List<SaleClientDTO>>  saleForName(@RequestParam String name){
        return this.iSaleService.saleForName(name);

    }

    @GetMapping("/listarPorNombreYFecha")
    private ResponseEntity<List<SaleClientDTO>> saleForName(@RequestParam String nombre,
                                                            @RequestParam Date fecha_inicial,
                                                            @RequestParam Date fecha_final){
        return this.iSaleService.saleForDateAndName(nombre, fecha_inicial, fecha_final);
    }

    @GetMapping("/descuentoJuego")
    private ResponseEntity<Object>  discountPlay (@RequestParam int opcionjuego){
        return this.iSaleService.discountPlay(opcionjuego);
    }

}
