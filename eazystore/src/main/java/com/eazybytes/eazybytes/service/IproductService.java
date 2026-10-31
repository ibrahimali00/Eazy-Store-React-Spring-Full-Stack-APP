package com.eazybytes.eazybytes.service;

import com.eazybytes.eazybytes.dto.ProductDto;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

public interface IproductService {


    List<ProductDto> getProducts();
}
