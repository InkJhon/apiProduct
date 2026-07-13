package com.inkjhon.v0.facade.impl;

import com.inkjhon.v0.business.dto.ProductDto;
import com.inkjhon.v0.business.impl.ProductService;
import com.inkjhon.v0.facade.dto.ProductRequestDTO;
import com.inkjhon.v0.facade.mapper.FacadeProductMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private FacadeProductMapper mapper;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody ProductRequestDTO request) {
        ProductDto businessDto = mapper.toBusinessDto(request);
        ProductDto created = productService.create(businessDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO request) {
        ProductDto businessDto = mapper.toBusinessDto(request);
        return ResponseEntity.ok(productService.update(id, businessDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}