package com.Product.InventorySystem.ProductEntity;

//THIS IS AN POJO CLASS IN THE SPRING BOOT APPLICATION POJO [PLAIN OLD JAVA OBJECT]
public class Products {

    //PRODUCT ID
    private Long productId;
    //PRODUCT NAME
    private String productName;
    //PRODUCT PRICE
    private double productPrice;
    //PRODUCT QUANTITY
    private int productQuantity;
    //PRODUCT CATEGORY
    private String productCategory;


    //BELOW ARE OF THE GETTERS AND OF THE SETTERS METHOD IN WHICH THEY WILL PLAY AN VERY IMP ROLE
    //FOR DISPLAYING OF THE DATA WITH ANY SINGLE GETTER AND THE SETTER NO DATA WILL BE SHOWED ON THE CONSOLE...
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }
}
