package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.dto.dtoClass.SaleDTO;
import com.softlond.store.entities.Product;
import com.softlond.store.entities.Sale;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SaleDTOConverter {
    @Autowired
    private ModelMapper modelMapper;

    public SaleDTO convertToDTO(Sale sale) {
        return modelMapper.map(sale, SaleDTO.class);
    }

    public Sale convertToEntity(SaleDTO saleDTO) {
        return modelMapper.map(saleDTO, Sale.class);
    }

}
