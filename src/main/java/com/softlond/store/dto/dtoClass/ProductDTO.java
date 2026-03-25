package com.softlond.store.dto.dtoClass;

import lombok.Data;

import java.io.Serializable;
@Data
public class ProductDTO implements Serializable {

    private Long id;
    private  String name;
    private  Float price;
    private Long categoryId;
}
