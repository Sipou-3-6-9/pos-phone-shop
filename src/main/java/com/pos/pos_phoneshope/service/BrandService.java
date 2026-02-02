package com.pos.pos_phoneshope.service;

import com.pos.pos_phoneshope.entity.Brand;

import java.util.List;
import java.util.Map;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Integer id);
    Brand update(Integer id, Brand brand);
//    List<Brand> getAll();
//    List<Brand> getAll(String name);
    List<Brand> getAll(Map<String, String> params);
}
