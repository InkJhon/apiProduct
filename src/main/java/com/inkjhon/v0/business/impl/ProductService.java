package com.inkjhon.v0.business.impl;

import com.inkjhon.v0.business.dao.entity.ProductEntity;
import com.inkjhon.v0.business.dao.mapper.DaoProductMapper;
import com.inkjhon.v0.business.dao.repository.ProductRepository;
import com.inkjhon.v0.business.dto.ProductDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    @Autowired
    private DaoProductMapper mapper;

    public ProductDto create(ProductDto dto) {
        ProductEntity entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    public List<ProductDto> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public ProductDto findById(Long id) {
        ProductEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        return mapper.toDto(entity);
    }

    public ProductDto update(Long id, ProductDto dto) {
        ProductEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        
        existing.setNombre(dto.getNombre());
        existing.setDescripcion(dto.getDescripcion());
        existing.setPrecio(dto.getPrecio());
        existing.setStock(dto.getStock());
        
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}