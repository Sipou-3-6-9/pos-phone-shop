package com.pos.pos_phoneshope.mapper;

import org.mapstruct.Mapper;
import com.pos.pos_phoneshope.dto.BrandDTO;
import com.pos.pos_phoneshope.entity.Brand;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BrandMapper {
	BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);
	Brand toBrand(BrandDTO dto);
	BrandDTO toBrandDTO(Brand entity);
}
