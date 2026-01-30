package com.pos.pos_phoneshope.service.impl;

import com.pos.pos_phoneshope.entity.Brand;
import com.pos.pos_phoneshope.exception.ApiException;
import com.pos.pos_phoneshope.exception.ResourceNotFoundException;
import com.pos.pos_phoneshope.repository.BrandRepository;
import com.pos.pos_phoneshope.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Optional;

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
}
