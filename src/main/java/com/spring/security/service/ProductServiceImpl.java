package com.spring.security.service;

import com.spring.security.dto.ProductRequestDto;
import com.spring.security.dto.ProductResponseDto;
import com.spring.security.entity.Product;
import com.spring.security.exception.ProductExistsException;
import com.spring.security.exception.ProductNotFoundException;
import com.spring.security.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public ProductResponseDto save(ProductRequestDto request) throws ProductExistsException {

        if (repository.existsByName(request.getName())) {
            throw new ProductExistsException("Product already exists with name : " + request.getName());
        }

        Product product = modelMapper.map(request, Product.class);

        Product savedProduct = repository.save(product);

        return modelMapper.map(savedProduct, ProductResponseDto.class);
    }

    @Override
    public List<ProductResponseDto> getAll() {

        return repository.findAll()
                .stream()
                .map(product -> modelMapper.map(product, ProductResponseDto.class))
                .toList();
    }
    @Override
    public ProductResponseDto getById(int id) throws ProductNotFoundException {

        Product product = findProductById(id);

        return modelMapper.map(product, ProductResponseDto.class);
    }
    @Override
    public ProductResponseDto update(int id, ProductRequestDto request) throws ProductNotFoundException {

        Product existingProduct = findProductById(id);

        existingProduct.setName(request.getName());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setCategory(request.getCategory());
        existingProduct.setAvailable(request.isAvailable());

        Product updatedProduct = repository.save(existingProduct);

        return modelMapper.map(updatedProduct, ProductResponseDto.class);
    }
    @Override
    public void deleteById(int id) throws ProductNotFoundException {
        Product product = findProductById(id);
        repository.delete(product);
    }
    private Product findProductById(int id) throws ProductNotFoundException {
        return repository.findById(id)
                .orElseThrow(() ->

                        new ProductNotFoundException(
                                "Product not found with id : "
                                        + id
                        )
                );
    }

}
