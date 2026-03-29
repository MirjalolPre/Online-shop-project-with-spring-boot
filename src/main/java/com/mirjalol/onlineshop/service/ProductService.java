package com.mirjalol.onlineshop.service;

import com.mirjalol.onlineshop.dto.request.ProductRequest;
import com.mirjalol.onlineshop.dto.response.ProductResponse;
import java.util.List;

public interface ProductService {
    ProductResponse create(ProductRequest request);
    ProductResponse getById(Long id);
    List<ProductResponse> getAll();
    List<ProductResponse> search(String name);
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);
}