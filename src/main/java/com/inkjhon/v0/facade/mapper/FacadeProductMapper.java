package com.inkjhon.v0.facade.mapper;

import com.inkjhon.v0.business.dto.ProductDto;
import com.inkjhon.v0.facade.dto.ProductRequestDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FacadeProductMapper {
    ProductDto toBusinessDto(ProductRequestDTO requestDTO);
}