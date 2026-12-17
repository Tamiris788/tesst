public class Doll {
    private String franchise;
    private int year;
    private int price;

    public Doll(String franchise, int year, int price) {
        this.franchise = franchise;
        this.year = year;
        this.price = price;
    }
    public void setfranchise(String franchise) {
        this.franchise = franchise;
    }
    public String getfranchise() {
        return this.franchise;
    }
    public void setyear(int year) {
        this.year = year;
    }
    public int getyear() {
        return this.year;
    }
    public void setprice(int price) {
        this.price = price;
    }
    public int getprice() {
        return this.price;
    }
}