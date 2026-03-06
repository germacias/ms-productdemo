package com.product.demo.msproductdemo.controller;

import com.product.demo.msproductdemo.entities.Product;
import com.product.demo.msproductdemo.service.ProductService;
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

    private final ProductService productService;

    @GetMapping
    public List<Product> listar() {
        return productService.listarTodos();
    }

    @PostMapping
    public Product crear(@RequestBody Product product) {
        return productService.crear(product);
    }

    @PutMapping("/{id}")
    public Product actualizar(@PathVariable Long id, @RequestBody Product nuevo) {
        return productService.actualizar(id, nuevo);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        productService.eliminar(id);
    }

}
