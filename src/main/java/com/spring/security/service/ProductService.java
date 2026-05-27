package com.spring.security.service;

import com.spring.security.dto.ProductRequestDto;
import com.spring.security.dto.ProductResponseDto;
import com.spring.security.exception.ProductExistsException;
import com.spring.security.exception.ProductNotFoundException;

import java.util.List;

public interface ProductService {
     /*
        CREATE PRODUCT
     */

    ProductResponseDto save(ProductRequestDto request) throws ProductExistsException;

    /*
        GET ALL PRODUCTS
     */

    List<ProductResponseDto> getAll();

    /*
        GET PRODUCT BY ID
     */

    ProductResponseDto getById(int id) throws ProductNotFoundException;
    /*
        UPDATE PRODUCT
     */

    ProductResponseDto update(int id, ProductRequestDto request) throws ProductNotFoundException;

    /*
        DELETE PRODUCT
     */

    void deleteById(int id) throws ProductNotFoundException;
}
