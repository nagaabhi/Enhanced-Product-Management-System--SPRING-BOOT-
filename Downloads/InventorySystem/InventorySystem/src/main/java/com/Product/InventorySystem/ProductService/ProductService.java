package com.Product.InventorySystem.ProductService;

import com.Product.InventorySystem.ProductEntity.Products;

import java.util.List;

public interface ProductService {

    List<Products> getAllProductDetails();
    String createNewProduct(Products products);
    String deleteProductById(Long productId);
    Products searchProductById(Long productId);
    List<Products> filterProductByPrice(double productPrice);
    String updateProductById(Products product, Long productId);


}
