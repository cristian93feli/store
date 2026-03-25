package com.softlond.store.service.implementations;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.dto.dtoConverter.CategoryDTOConverter;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Product;
import com.softlond.store.repository.contracts.ICategoryRepository;
import com.softlond.store.service.contracts.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private ICategoryRepository iCategoryRepository;

    @Autowired
    private CategoryDTOConverter categoryDTOConverter;
    @Override
    public ResponseEntity<List<CategoryDTO>> findAll() {
        try {

            List<CategoryDTO> categoria = this.iCategoryRepository.findAll().stream()
                    .map(categoryDTOConverter::convertToDTO)
                    .collect(Collectors.toList());
            return new ResponseEntity<List<CategoryDTO>>(categoria, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<CategoryDTO> create(CategoryDTO category) {
        try {
            CategoryDTO categoriaNueva = categoryDTOConverter.convertToDTO(this.iCategoryRepository
                .save(categoryDTOConverter.convertToEntity(category)));
        return new ResponseEntity<CategoryDTO>(categoriaNueva, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @Override
    public ResponseEntity<CategoryDTO> getById(Long id) {
        try {
            Optional<Category> categoriaConsultada = this.iCategoryRepository.findById(id);

            if (categoriaConsultada.isPresent()) {
                return new ResponseEntity<>(categoryDTOConverter.convertToDTO(categoriaConsultada.get()), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<CategoryDTO> update(CategoryDTO category) {
        try {
            CategoryDTO updateCategory = categoryDTOConverter.convertToDTO(this
                    .iCategoryRepository.save(categoryDTOConverter
                            .convertToEntity(category)));
        return new ResponseEntity<CategoryDTO>(updateCategory, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Boolean> delete(Long id) {
        try {
        this.iCategoryRepository.deleteById(id);
        return new ResponseEntity<Boolean>(true, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
