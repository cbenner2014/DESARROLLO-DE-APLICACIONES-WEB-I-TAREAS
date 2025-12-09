package com.cibertec.dto.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.cibertec.dto.DTO.ProductoDTO;
import com.cibertec.dto.Mapper.ProductoMapper;
import com.cibertec.dto.entity.ProductoEntity;
import com.cibertec.dto.repo.ProductoRepository;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // GET /api/productos → lista desde BD
    @GetMapping
    public List<ProductoDTO> listarProductos() {
        List<ProductoEntity> entidades = productoRepository.findAll();
        return ProductoMapper.toDTOList(entidades);
    }

    // GET /api/productos/{id} → un producto por ID
    @GetMapping("/{id}")
    public ProductoDTO obtenerProducto(@PathVariable Integer id) {
        ProductoEntity entity = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return ProductoMapper.toDTO(entity);
    }
}
