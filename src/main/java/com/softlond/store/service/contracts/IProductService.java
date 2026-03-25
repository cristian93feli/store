package com.softlond.store.service.contracts;

import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Product;
import org.springframework.data.annotation.Id;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IProductService {
    public ResponseEntity<List<ProductDTO>> findAll();
    public ResponseEntity<ProductDTO> create(ProductDTO product);

    public ResponseEntity<ProductDTO>  getById(Long id);

    public ResponseEntity<ProductDTO> update(ProductDTO product);

    public ResponseEntity<Boolean> delete(Long id);
}
