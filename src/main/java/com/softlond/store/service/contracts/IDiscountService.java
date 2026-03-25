package com.softlond.store.service.contracts;

import com.softlond.store.dto.dtoClass.DiscountDTO;
import com.softlond.store.dto.dtoClass.ProductDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IDiscountService {

    public ResponseEntity<DiscountDTO> create(DiscountDTO discountDTO);

    public ResponseEntity<DiscountDTO> update(DiscountDTO discountDTO);

    public ResponseEntity<List<DiscountDTO>> findAll();

    public Object DiscountByName(String nombre);
}
