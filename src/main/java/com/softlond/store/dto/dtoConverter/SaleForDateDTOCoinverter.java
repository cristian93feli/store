package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.SaleClientDTO;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SaleForDateDTOCoinverter {
    @Autowired
    private ModelMapper modelMapper;

    public SaleClientDTO convertToDTO(Object object) {

        return modelMapper.map(object, SaleClientDTO.class);
    }

    //public Sale convertToEntity(SaleForDateDTO saleDTO) {
       // return modelMapper.map(saleDTO, Sale.class);
   // }

}
