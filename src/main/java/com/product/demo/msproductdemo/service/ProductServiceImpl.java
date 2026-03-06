package com.product.demo.msproductdemo.service;

import com.product.demo.msproductdemo.entities.Product;
import com.product.demo.msproductdemo.repository.ProductoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductoRepository productRepository;

    @Override
    public List<Product> listarTodos() {
        return List.of(productRepository.findAll().toArray(new Product[0]));
    }

    @Override
    public Product crear(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product actualizar(Long id, Product nuevo) {
        return productRepository.findById(id)
                .map(p -> {
                    p.setNombre(nuevo.getNombre());
                    p.setPrecio(nuevo.getPrecio());
                    return productRepository.save(p);
                }).orElseGet(() -> productRepository.save(nuevo));
    }

    @Override
    public void eliminar(Long id) {
        productRepository.deleteById(id);
    }
}
