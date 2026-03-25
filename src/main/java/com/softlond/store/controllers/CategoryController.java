package com.softlond.store.controllers;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Product;
import com.softlond.store.service.contracts.ICategoryService;
import com.softlond.store.service.implementations.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private ICategoryService iCategoryService;

    @GetMapping("/list")
    public ResponseEntity<List<CategoryDTO>> findAll(){
        return this.iCategoryService.findAll();
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> create(@RequestBody CategoryDTO category){
        return this.iCategoryService.create(category);
    }

    @GetMapping
    public ResponseEntity<CategoryDTO> getById(@RequestParam(required = false) Long id){
        return this.iCategoryService.getById(id);
    }

    @PutMapping
    public ResponseEntity<CategoryDTO> update(@RequestBody CategoryDTO category){
        return this.iCategoryService.update(category);
    }

    @DeleteMapping
    public ResponseEntity<Boolean> delete(@RequestParam Long id){
        return this.iCategoryService.delete(id);
    }





}
