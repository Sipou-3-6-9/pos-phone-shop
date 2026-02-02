package com.pos.pos_phoneshope.service.impl;

import com.pos.pos_phoneshope.entity.Brand;
import com.pos.pos_phoneshope.exception.ResourceNotFoundException;
import com.pos.pos_phoneshope.repository.BrandRepository;
import com.pos.pos_phoneshope.service.BrandService;
import com.pos.pos_phoneshope.specification.BrandFilter;
import com.pos.pos_phoneshope.specification.BrandSpec;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand getById(Integer id) {
//        Optional<Brand> brandOptional = brandRepository.findById(id);
//
//        if(brandOptional.isPresent()){
//            return brandOptional.get();
//        }

//        throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "Brand id = " + id + "not found");
//        throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "Brand id = %d not found".formatted(id));
        return brandRepository.findById(id)
//            .orElseThrow(()->new HttpClientErrorException(HttpStatus.NOT_FOUND, String.format("Brand id = %d not found",id)));
            .orElseThrow(()-> new ResourceNotFoundException("Brand", id));
    }

    @Override
    public Brand update(Integer id, Brand brandUpdate) {
        Brand brand = getById(id);
        brand.setName(brandUpdate.getName());//@TODO improve update
        return brandRepository.save(brand);
    }


//    @Override
//    public List<Brand> getAll() {
//        return brandRepository.findAll();
//    }

//    @Override
//    public List<Brand> getAll(String name) {
////        return brandRepository.findByNameLike("%"+name+"%");
//        return brandRepository.findByNameContaining(name);
//    }
    @Override
    public List<Brand> getAll(Map<String, String> params) {

        BrandFilter brandFilter = new BrandFilter();

        if(params.containsKey("name")){
            String name = params.get("name");
            brandFilter.setName(name);
        }

        if(params.containsKey("id")){
            String id = params.get("id");
            brandFilter.setId(Integer.parseInt(id));
        }

        BrandSpec brandSpec = new BrandSpec(brandFilter);

        return brandRepository.findAll(brandSpec);

    }
}
