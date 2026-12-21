package Dollstore;

public class Order {
    private int orderNumber;
    private double totalPrice;
    private boolean paid;

    public Order() {
    }

    public Order(int orderNumber, double totalPrice, boolean paid) {
        this.orderNumber = orderNumber;
        this.totalPrice = totalPrice;
        this.paid = paid;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public int getOrderNumber() {
        return this.orderNumber;
    }

    public void setTotalPrice(double totalPrice) {
        if (totalPrice >= 0) {
            this.totalPrice = totalPrice;
        } else {
            System.out.println("Invalid price");
        }
    }

    public double getTotalPrice() {
        return this.totalPrice;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public boolean getPaid() {
        return this.paid;
    }

    public double remainingPayment() {
        if (this.paid) {
            return 0;
        } else {
            return this.totalPrice;
        }
    }

    public void payOrder() {
        this.paid = true;
    }
}