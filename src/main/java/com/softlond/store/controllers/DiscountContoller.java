package com.softlond.store.controllers;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.dto.dtoClass.ClienteDTO;
import com.softlond.store.dto.dtoClass.DiscountDTO;
import com.softlond.store.service.contracts.IDiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/discount")
public class DiscountContoller {

    @Autowired
    private IDiscountService iDiscountService;

    @GetMapping
    public ResponseEntity<List<DiscountDTO>> findAll(){
        return this.iDiscountService.findAll();
    }

    @PostMapping
    public ResponseEntity<DiscountDTO> create(@RequestBody DiscountDTO discountDTO){
        return this.iDiscountService.create(discountDTO);
    }

    @PutMapping
    public ResponseEntity<DiscountDTO> update(@RequestBody DiscountDTO discountDTO){
        return iDiscountService.update(discountDTO);
    }

}
