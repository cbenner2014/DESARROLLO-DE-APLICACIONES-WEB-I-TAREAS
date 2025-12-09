package com.cibertec.dto.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.dto.entity.ProductoEntity;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Integer>{

}
