package com.cibertec.dto.Mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.cibertec.dto.DTO.ProductoDTO;
import com.cibertec.dto.entity.ProductoEntity;

public class ProductoMapper {

    // Entity -> DTO
    public static ProductoDTO toDTO(ProductoEntity entity) {
        if (entity == null) return null;

        return ProductoDTO.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .precio(entity.getPrecio())
                .build();
    }

    // DTO -> Entity
    public static ProductoEntity toEntity(ProductoDTO dto) {
        if (dto == null) return null;

        return ProductoEntity.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .precio(dto.getPrecio())
                // Valores por defecto, porque el DTO no los trae
                .categoria("GENERAL")
                .descripcion(null)
                .build();
    }

    // Lista de Entity -> Lista de DTO (útil para listar productos)
    public static List<ProductoDTO> toDTOList(List<ProductoEntity> entities) {
        return entities.stream()
                .map(ProductoMapper::toDTO)
                .collect(Collectors.toList());
    }
}
