package com.eazybytes.eazybytes.controller;

import com.eazybytes.eazybytes.dto.ProductDto;
import com.eazybytes.eazybytes.service.IproductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor
//@CrossOrigin(origins = "http://localhost:5173" )
public class ProductController {

    private final IproductService iproductService;


    @GetMapping
    public ResponseEntity<List<ProductDto>> getProducts() {

         List<ProductDto> products = iproductService.getProducts();

        return ResponseEntity.ok().body(products);
    }
}
