package com.inkjhon.v0.business.dao.mapper;

import com.inkjhon.v0.business.dao.entity.ProductEntity;
import com.inkjhon.v0.business.dto.ProductDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DaoProductMapper {
    ProductEntity toEntity(ProductDto dto);
    ProductDto toDto(ProductEntity entity);
}