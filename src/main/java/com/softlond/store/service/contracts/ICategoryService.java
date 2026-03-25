package com.softlond.store.service.contracts;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ICategoryService {
    public ResponseEntity<List<CategoryDTO>>  findAll();

    public ResponseEntity<CategoryDTO> create(CategoryDTO category);

    public ResponseEntity<CategoryDTO>  getById(Long id);

    public ResponseEntity<CategoryDTO> update(CategoryDTO category);

    public ResponseEntity<Boolean> delete(Long id);
}
