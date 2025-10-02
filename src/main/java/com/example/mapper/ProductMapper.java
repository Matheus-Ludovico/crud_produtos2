package com.example.mapper;

import com.example.dto.ProductRequestDTO;
import com.example.dto.ProductResponseDTO;
import com.example.model.Product;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductMapper {

    public Product toEntity(ProductRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Product product = new Product();
        product.nome = dto.getNome();
        product.descricao = dto.getDescricao();
        product.preco = dto.getPreco();

        return product;
    }

    public ProductResponseDTO toResponseDTO(Product product) {
        if (product == null) {
            return null;
        }

        return new ProductResponseDTO(
            product.id,
            product.nome,
            product.descricao,
            product.preco
        );
    }

    public List<ProductResponseDTO> toResponseDTOList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return List.of();
        }

        return products.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void updateEntityFromDTO(ProductRequestDTO dto, Product product) {
        if (dto == null || product == null) {
            return;
        }

        product.nome = dto.getNome();
        product.descricao = dto.getDescricao();
        product.preco = dto.getPreco();
    }
}