package com.softlond.store.service.implementations;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.dto.dtoClass.DiscountDTO;
import com.softlond.store.dto.dtoConverter.DiscountDTOConverter;
import com.softlond.store.repository.contracts.IDiscountRepository;
import com.softlond.store.service.contracts.IDiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DiscountService implements IDiscountService {

    @Autowired
    private IDiscountRepository iDiscountRepository;

    @Autowired
    private DiscountDTOConverter discountDTOConverter;

    @Override
    public ResponseEntity<DiscountDTO> create(DiscountDTO discountDTO) {
        try {
            DiscountDTO discountNew = discountDTOConverter.convertToDTO(this.iDiscountRepository
                    .save(discountDTOConverter.convertToEntity(discountDTO)));
            return new ResponseEntity<DiscountDTO>(discountNew, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<DiscountDTO> update(DiscountDTO discountDTO) {
        try {
            DiscountDTO updateDiscount = discountDTOConverter.convertToDTO(this
                    .iDiscountRepository.save(discountDTOConverter
                            .convertToEntity(discountDTO)));
            return new ResponseEntity<DiscountDTO>(updateDiscount, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<List<DiscountDTO>> findAll() {
        try {

            List<DiscountDTO> discount = this.iDiscountRepository.findAll().stream()
                    .map(discountDTOConverter::convertToDTO)
                    .collect(Collectors.toList());
            return new ResponseEntity<List<DiscountDTO>>(discount, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public Object DiscountByName(String nombre) {
        return this.iDiscountRepository.DiscountByName(nombre);
    }
}
