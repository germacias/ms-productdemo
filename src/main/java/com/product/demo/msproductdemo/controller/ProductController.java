package com.product.demo.msproductdemo.controller;

import com.product.demo.msproductdemo.entities.Product;
import com.product.demo.msproductdemo.repository.ProductoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductController {

    private final ProductoRepository repository;

    @GetMapping
    public List<Product> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Product crear(@RequestBody Product product) {
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product actualizar(@PathVariable Long id, @RequestBody Product nuevo) {
        return repository.findById(id)
                .map(p -> {
                    p.setNombre(nuevo.getNombre());
                    p.setPrecio(nuevo.getPrecio());
                    return repository.save(p);
                }).orElseGet(() -> repository.save(nuevo));
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
