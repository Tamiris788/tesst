package Dollstore;

public class Doll {
    private String franchise;
    private int year;
    private int price;

    private static int count = 0;

    public Doll() {
        count++;
    }

    public Doll(String franchise, int year, int price) {
        this.franchise = franchise;
        this.year = year;
        this.price = price;
        count++;
    }

    public void setFranchise(String franchise) {
        this.franchise = franchise;
    }

    public String getFranchise() {
        return this.franchise;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getYear() {
        return this.year;
    }

    public void setPrice(int price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price");
        }
    }

    public int getPrice() {
        return this.price;
    }

    public double discountedPrice() {
        return this.price * 0.9;
    }

    public void increasePrice(int amount) {
        if (amount > 0) {
            this.price = this.price + amount;
        }
    }

    public static int getCount() {
        return count;
    }

}