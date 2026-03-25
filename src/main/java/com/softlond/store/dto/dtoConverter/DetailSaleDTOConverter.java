package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.DetailSaleDTO;
import com.softlond.store.entities.DetailSale;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DetailSaleDTOConverter {
    @Autowired
    private ModelMapper modelMapper;

    public DetailSaleDTO convertToDTO(DetailSale detailSale) {
        return modelMapper.map(detailSale, DetailSaleDTO.class);
    }

    public DetailSale convertToEntity(DetailSaleDTO detailSaleDTO) {
        return modelMapper.map(detailSaleDTO, DetailSale.class);
    }

}
