package com.pos.pos_phoneshope.service;

import com.pos.pos_phoneshope.entity.Brand;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Integer id);
    Brand update(Integer id, Brand brand);
}
