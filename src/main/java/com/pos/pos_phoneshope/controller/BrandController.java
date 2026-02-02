package com.pos.pos_phoneshope.controller;

import com.pos.pos_phoneshope.dto.BrandDTO;
import com.pos.pos_phoneshope.entity.Brand;
import com.pos.pos_phoneshope.mapper.BrandMapper;
import com.pos.pos_phoneshope.service.BrandService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@RestController
@RequestMapping("brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
//        Brand brand = Mapper.toBrand(brandDTO);
        Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
        brand = brandService.create(brand);
//        return ResponseEntity.ok(Mapper.toBrandDTO(brand));
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
    }


    @GetMapping("{id}")
    public ResponseEntity<?> getOneBrand(@PathVariable("id") Integer brandId) {
        Brand brand = brandService.getById(brandId);
//        return ResponseEntity.ok(Mapper.toBrandDTO(brand));
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO brandDTO) {
//        Brand brand = Mapper.toBrand(brandDTO);
        Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
        Brand updateBrand = brandService.update(brandId, brand);
//        return  ResponseEntity.ok(Mapper.toBrandDTO(updateBrand));
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(updateBrand));
    }

//    @GetMapping
//    public ResponseEntity<?> getAll(@RequestParam("name") String name){
//        List<BrandDTO> list = brandService.getAll(name)
//                .stream()
//                .map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
//                .collect(Collectors.toList());

    /// /        return ResponseEntity.ok(brandService.getAll());
//        return ResponseEntity.ok(list);
//    }
    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam Map<String, String> params) {
        List<BrandDTO> list = brandService.getAll(params)
                .stream()
                .map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}
