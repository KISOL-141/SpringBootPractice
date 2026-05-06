package Entity;

public class Order {
    private int id;
    private String customerName;
    private double amount;
    private String status;
    private String city;
    private int itemsCount;
    public int getId() {
        return id;
    }
    public Order(int id, String customerName, double amount, String status, String city, int itemsCount) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
        this.city = city;
        this.itemsCount = itemsCount;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public int getItemsCount() {
        return itemsCount;
    }
    public void setItemsCount(int itemsCount) {
        this.itemsCount = itemsCount;
    }
    
}
