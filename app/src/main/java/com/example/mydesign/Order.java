package com.example.mydesign;

public class Order {
    private String name;
    private String phone;
    private String deliveryAddress;
    private String paymentMethod;
    private double totalAmount;
    private int quantity;
    private String productImage;
    private String productName;
    private String orderId;
    private String deliveryDate;
    private String orderStatus;

    // Empty constructor required for Firebase
    public Order() {
    }

    // Updated constructor matching your parameters
    public Order(String name, String phone, String deliveryAddress, String paymentMethod, double totalAmount,
                 int quantity, String productImage, String productName, String orderId,
                 String deliveryDate, String orderStatus) {
        this.name = name;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.quantity = quantity;
        this.productImage = productImage;
        this.productName = productName;
        this.orderId = orderId;
        this.deliveryDate = deliveryDate;
        this.orderStatus = orderStatus;
    }

    // Getters and Setters for all fields
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    // Fixed getStatus() method
    public boolean getStatus() {
        return "Delivered".equalsIgnoreCase(orderStatus);
    }
}