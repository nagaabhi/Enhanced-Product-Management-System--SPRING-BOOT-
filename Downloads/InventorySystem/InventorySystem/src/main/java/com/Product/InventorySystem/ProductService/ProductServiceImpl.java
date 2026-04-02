package com.Product.InventorySystem.ProductService;

import com.Product.InventorySystem.ProductEntity.Products;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {


    //THIS WILL ACT AS DATA BASED FOR THIS PRESENT PRODUCTS APPLICATION
    private List<Products> productData = new ArrayList<>();

    //THIS METHOD WILL DISPLAY ALL THE DETAILS OF THE PRODUCTS FROM THE ARRAY LIST
    @Override
    public List<Products> getAllProductDetails() {
        return productData;
    }

    //THIS METHOD WILL CREATE AN NEW PRODUCT
    @Override
    public String createNewProduct(Products products) {
        productData.add(products);
        return "Product Created Successfully";
    }

    //THIS METHOD WILL DELETE THE PRODUCT FROM THE ARRAY LIST BASED ON THE PRODUCT ID
    @Override
    public String deleteProductById(Long productId) {
        Optional<Products> deleteProductById = productData.stream().
                filter((product) -> product.getProductId().equals(productId)).findFirst();
        if(deleteProductById.isPresent()){
            Products productFoundToDelete = deleteProductById.get();
            productData.remove(productFoundToDelete);
            return "Product Deleted with id: "  + productId;

        }

        return "No Product Found with id: " + productId;
    }

    //THIS METHOD WILL SEARCH THE PRODUCT BASED ON THE PRODUCT ID
    @Override
    public Products searchProductById(Long productId) {
        Optional<Products> searchProductById = productData.stream().
                filter((product) -> product.getProductId().equals(productId)).findFirst();
        if(searchProductById.isPresent()){
            return searchProductById.get();
        }
        return searchProductById.get();
    }

    //THIS METHOD WILL FILTER THE PRODUCTS BASED ON THE PRICE
    @Override
    public List<Products> filterProductByPrice(double productPrice) {
        List<Products> filteredProducts = productData.stream().
                filter((products) -> products.getProductPrice() > productPrice).toList();
        return filteredProducts;
    }

    //THIS METHOD WILL UPDATE THE EXISTING PRODUCT BY ID
    @Override
    public String updateProductById(Products product, Long productId) {
        Products productToUpdate = productData.stream().
                filter((prd) -> prd.getProductId().equals(productId)).findFirst().get();
        if(productToUpdate != null){
            productToUpdate.setProductName(product.getProductName());
            productToUpdate.setProductQuantity(product.getProductQuantity());


        }
        return "Product Updated with id: " + productId;
    }
}
