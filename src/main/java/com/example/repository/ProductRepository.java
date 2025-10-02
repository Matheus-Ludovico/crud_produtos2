package com.example.repository;

import com.example.model.Product;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {

    public List<Product> findAllProducts() {
        return listAll();
    }

    public Optional<Product> findProductById(Long id) {
        return findByIdOptional(id);
    }

    public Product saveProduct(Product product) {
        persist(product);
        return product;
    }

    public Product updateProduct(Product product) {
        return getEntityManager().merge(product);
    }

    public boolean deleteProductById(Long id) {
        return deleteById(id);
    }

    public List<Product> findByNome(String nome) {
        return list("nome LIKE ?1", "%" + nome + "%");
    }
}