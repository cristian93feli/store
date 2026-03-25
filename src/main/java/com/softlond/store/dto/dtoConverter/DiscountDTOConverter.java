package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.DiscountDTO;
import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Discount;
import com.softlond.store.entities.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DiscountDTOConverter {

    @Autowired
    private ModelMapper modelMapper;

    public DiscountDTO convertToDTO(Discount discount) {

        return modelMapper.map(discount, DiscountDTO.class);
    }

    public Discount convertToEntity(DiscountDTO discountDTO) {
        return modelMapper.map(discountDTO, Discount.class);
    }

}
