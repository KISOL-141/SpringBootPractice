package dto;

import java.util.List;

import Entity.Order;

public class OrderSummaryResponse {
    private int totalOrders;
    private double totalAmount;
    private double discountedAmount;
    private List<Order> eligibleOrders;
    
    public OrderSummaryResponse(int totalOrders, double totalAmount, double discountedAmount,
            List<Order> eligibleOrders) {
        this.totalOrders = totalOrders;
        this.totalAmount = totalAmount;
        this.discountedAmount = discountedAmount;
        this.eligibleOrders = eligibleOrders;
    }
    public int getTotalOrders() {
        return totalOrders;
    }
    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public double getDiscountedAmount() {
        return discountedAmount;
    }
    public void setDiscountedAmount(double discountedAmount) {
        this.discountedAmount = discountedAmount;
    }
    public List<Order> getEligibleOrders() {
        return eligibleOrders;
    }
    public void setEligibleOrders(List<Order> eligibleOrders) {
        this.eligibleOrders = eligibleOrders;
    }
    
}
