package com.product.demo.msproductdemo.service;

import com.product.demo.msproductdemo.entities.Product;
import java.util.List;

public interface ProductService {

    List<Product> listarTodos();
    Product crear(Product product);
    Product actualizar(Long id, Product nuevo);
    void eliminar(Long id);


}
