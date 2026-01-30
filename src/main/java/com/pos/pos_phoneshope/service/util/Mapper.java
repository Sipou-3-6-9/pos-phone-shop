package com.pos.pos_phoneshope.service.util;

import com.pos.pos_phoneshope.dto.BrandDTO;
import com.pos.pos_phoneshope.entity.Brand;

public class Mapper {
    public static Brand toBrand(BrandDTO dto){
        Brand brand = new Brand();
//        brand.setId(dto.getId());
        brand.setName((dto.getName()));
        return brand;
    }
    public static BrandDTO toBrandDTO(Brand brand){
        BrandDTO brandDTO = new BrandDTO();
        brandDTO.setName(brand.getName());
        return brandDTO;
    }
}

