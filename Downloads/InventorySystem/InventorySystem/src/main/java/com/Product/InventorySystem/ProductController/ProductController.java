package com.Product.InventorySystem.ProductController;

import com.Product.InventorySystem.ProductEntity.Products;
import com.Product.InventorySystem.ProductService.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

//THIS IS AN CONTROLLER CLASS WHERE ALL THE REST CONTROLLERS WILL MAP TO THE PARTICULAR METHOD FOR SPECIFIC
//REQUESTS IN THE APPLICATION AND IT WILL MAP TO THE SERVICE CLASS METHOD IN WHICH MAIN LOGIC RESIDES.
@RestController
@RequestMapping("/api")
public class ProductController {

    //REFERENCE FOR THE PRODUCT SERVICE CLASS
    @Autowired
    private ProductService productService;

    //THIS CONTROLLER IS MAPPED TO GET ALL THE DETAILS OF THE PRODUCTS
    @GetMapping("/public/products/details")
    public ResponseEntity<List<Products>> getAllProductDetails(){
        return new ResponseEntity<>(productService.getAllProductDetails(), HttpStatus.OK);
    }

    //THIS CONTROLLER IS MAPPED TO CREATE A NEW PRODUCT
    @PostMapping("/admin/products/create")
    public ResponseEntity<String> createNewProduct(@RequestBody Products products){
        return new ResponseEntity<>(productService.createNewProduct(products), HttpStatus.CREATED);
    }

    //THIS CONTROLLER IS MAPPED TO DELETE THE PRODUCT FROM THE ARRAY LIST BASED ON THE PRODUCT ID
    @DeleteMapping("/public/products/delete/{productId}")
    public ResponseEntity<?> deleteProductById(@PathVariable Long productId){
            Products searchProductById = productService.searchProductById(productId);
            if(searchProductById != null){
                return new ResponseEntity<>(searchProductById, HttpStatus.OK);
            }
        return new ResponseEntity<>("No Product Found with id: " + productId, HttpStatus.NOT_FOUND);

    }

    //THIS CONTROLLER IS MAPPED TO SEARCH THE SINGLE PRODUCT FROM THE ARRAY LIST BASED ON THE PRODUCT ID
    @GetMapping("/public/products/searchProducts/{productId}")
    public ResponseEntity<?> searchProductById(@PathVariable Long productId){

        try{
            return new ResponseEntity<>(productService.searchProductById(productId), HttpStatus.OK);
        }catch (ResponseStatusException e){
            return new ResponseEntity<>(productService.searchProductById(productId),  e.getStatusCode());
        }
    }

    //THIS CONTROLLER MAPPED TO FILTER THE PRODUCTS BASED ON THE PRODUCT PRICE
    @GetMapping("/public/products/filterProducts/{productAmount}")
    public ResponseEntity<?> filterProductsByPrice(@PathVariable double productAmount){
        List<Products> filteredProducts = productService.filterProductByPrice(productAmount);

        if(filteredProducts.isEmpty()){
            return new ResponseEntity<>("No Product Found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(filteredProducts, HttpStatus.OK);
    }

    //THIS CONTROLLER IS MAPPED TO UPDATE THE EXISTING PRODUCT 
    @PutMapping("/admin/products/updateProduct/{productId}")
    public ResponseEntity<String> updateProductById(@RequestBody Products products, @PathVariable Long productId){
        String updatedProduct = productService.updateProductById(products, productId);
        return new ResponseEntity<>("Product Updated With Id: " + productId, HttpStatus.OK);
    }


}
