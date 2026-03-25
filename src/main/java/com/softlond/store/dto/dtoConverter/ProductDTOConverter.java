package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductDTOConverter {

    @Autowired
    private ModelMapper modelMapper;

    public ProductDTO convertToDTO(Product product) {
        return modelMapper.map(product, ProductDTO.class);
    }

    public Product convertToEntity(ProductDTO productDTO) {
        return modelMapper.map(productDTO, Product.class);
    }
}
