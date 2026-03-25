package com.softlond.store.controllers;

import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Product;
import com.softlond.store.repository.contracts.IProductRepository;
import com.softlond.store.service.contracts.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping("/list")
    private ResponseEntity<List<ProductDTO>> getAllProducts(){
        return this.productService.findAll();
    }

    @GetMapping("/listPorId")
    private ResponseEntity<ProductDTO> getAllProductsPorId(@RequestParam(required = false) Long id){
        return this.productService.getById(id);
    }

    @PostMapping("/create")
    private ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO product){
        return this.productService.create(product);
    }

    @PutMapping("/update")
    private ResponseEntity<ProductDTO> updateProduct(@RequestBody ProductDTO product){
        return this.productService.update(product);
    }

    @DeleteMapping("/delete")
    private ResponseEntity<Boolean> delete(@RequestParam Long id){
        return this.productService.delete(id);
    }
}
