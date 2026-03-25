package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.CategoryDTO;
import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryDTOConverter {
    @Autowired
    private ModelMapper modelMapper;

    public CategoryDTO convertToDTO(Category category) {
        return modelMapper.map(category, CategoryDTO.class);
    }

    public Category convertToEntity(CategoryDTO categoryDTO) {

        return modelMapper.map(categoryDTO, Category.class);
    }
}
