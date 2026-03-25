package com.softlond.store.service.implementations;

import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.dto.dtoConverter.ProductDTOConverter;
import com.softlond.store.entities.Product;
import com.softlond.store.repository.contracts.IProductRepository;
import com.softlond.store.service.contracts.IProductService;
import org.apache.logging.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class ProductService implements IProductService {

   //private static final Logger logger = LogManager.getLogger().
    @Autowired
    private IProductRepository productRepository;
    @Autowired
    private ProductDTOConverter productDTOConverter;
    @Override
    public ResponseEntity<List<ProductDTO>> findAll() {
        ResponseEntity<List<ProductDTO>> response = null;
        try {

            response = new ResponseEntity<>(HttpStatus.OK);
            List<Product> products = this.productRepository.findAll();
            List<ProductDTO> productDTOs = products.stream()
                    .map(productDTOConverter::convertToDTO)
                    .collect(Collectors.toList());
            response = new ResponseEntity<List<ProductDTO>>(productDTOs, HttpStatus.OK);
            return response;
        } catch (Exception e) {
            response = new ResponseEntity<List<ProductDTO>>(HttpStatus.INTERNAL_SERVER_ERROR);
            return response;
        }
    }

   @Override
    public ResponseEntity<ProductDTO> create(ProductDTO product) {
        try {
            //Product productSave = this.productRepository.save(productDTOConverter.convertToEntity(product));
            ProductDTO productSave = productDTOConverter.convertToDTO(this.productRepository.save(productDTOConverter
                    .convertToEntity(product)));
            return new ResponseEntity<ProductDTO>(productSave, HttpStatus.CREATED);
        }catch (IllegalArgumentException e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @Override
    public ResponseEntity<ProductDTO> getById(Long id) {


        try {
                 Optional<Product> getProduct = this.productRepository.findById(id);

            if (getProduct.isPresent()) {
                return new ResponseEntity<>(productDTOConverter.convertToDTO(getProduct.get()), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (IllegalArgumentException e){

        }
        return null;
    }

    @Override
    public ResponseEntity<ProductDTO> update(ProductDTO product) {
        ResponseEntity<Product> response = new ResponseEntity<>(HttpStatus.OK);
        try {
            ProductDTO updateProduct = productDTOConverter.convertToDTO(this.productRepository.save(productDTOConverter
                    .convertToEntity(product)));
            return new ResponseEntity<ProductDTO>(updateProduct , HttpStatus.OK);

        }catch (Exception e){

            return new ResponseEntity<ProductDTO>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @Override
    public ResponseEntity<Boolean> delete(Long id) {

        try {
            this.productRepository.deleteById(id);
            return new ResponseEntity<Boolean>(true, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
