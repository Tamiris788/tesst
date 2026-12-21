package Dollstore;

public class Customer {
    private int id;
    private int orderNumber;
    private double balance;

    public Customer() {
    }

    public Customer(int id, int orderNumber, double balance) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.balance = balance;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public int getOrderNumber() {
        return this.orderNumber;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance");
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public boolean canAfford(double price) {
        return price >= 0 && this.balance >= price;
    }

    public void addBalance(double amount) {
        if (amount > 0) {
            this.balance = this.balance + amount;
        }
    }
}
