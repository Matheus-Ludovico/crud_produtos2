package com.example.service;

import com.example.dto.ProductRequestDTO;
import com.example.dto.ProductResponseDTO;
import com.example.mapper.ProductMapper;
import com.example.model.Product;
import com.example.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository productRepository;

    @Inject
    ProductMapper productMapper;

    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAllProducts();
        return productMapper.toResponseDTOList(products);
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findProductById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado com id: " + id));
        return productMapper.toResponseDTO(product);
    }

    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Product product = productMapper.toEntity(requestDTO);
        Product savedProduct = productRepository.saveProduct(product);
        return productMapper.toResponseDTO(savedProduct);
    }

    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        Product existingProduct = productRepository.findProductById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado com id: " + id));

        productMapper.updateEntityFromDTO(requestDTO, existingProduct);
        Product updatedProduct = productRepository.updateProduct(existingProduct);
        return productMapper.toResponseDTO(updatedProduct);
    }

    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.findProductById(id).isPresent()) {
            throw new NotFoundException("Produto não encontrado com id: " + id);
        }
        productRepository.deleteProductById(id);
    }

    public List<ProductResponseDTO> findProductsByNome(String nome) {
        List<Product> products = productRepository.findByNome(nome);
        return productMapper.toResponseDTOList(products);
    }
}