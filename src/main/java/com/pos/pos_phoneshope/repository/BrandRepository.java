package com.pos.pos_phoneshope.repository;

import com.pos.pos_phoneshope.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer>, JpaSpecificationExecutor<Brand> {
    List<Brand> findByNameLike(String name);
    List<Brand> findByNameContaining(String name);
}
