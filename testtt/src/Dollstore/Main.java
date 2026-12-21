package Dollstore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Doll doll1 = new Doll("Barbie", 2009, 8000);
        Doll doll2 = new Doll("Monster High", 2010, 15000);
        Doll doll3 = new Doll();

        System.out.print("Enter doll franchise: ");
        doll3.setFranchise(scanner.nextLine());

        System.out.print("Enter doll year: ");
        doll3.setYear(scanner.nextInt());

        System.out.print("Enter doll price: ");
        doll3.setPrice(scanner.nextInt());

        System.out.println("\nDolls:");

        Doll[] dolls = {doll1, doll2, doll3};

        for (int i = 0; i < dolls.length; i++) {
            System.out.println(dolls[i].getFranchise());
            System.out.println(dolls[i].getYear());
            System.out.println(dolls[i].getPrice());
        }

        System.out.println("\nPrice before: " + doll1.getPrice());
        doll1.increasePrice(1000);
        System.out.println("Price after: " + doll1.getPrice());

        System.out.println("Discounted price: "
                + doll1.discountedPrice());

        Customer customer = new Customer(1, 101, 20000);

        System.out.println("\nDollstore.Doll.Customer ID: " + customer.getId());
        System.out.println("Dollstore.Order number: " + customer.getOrderNumber());
        System.out.println("Balance before: " + customer.getBalance());

        customer.setBalance(25000);
        System.out.println("Balance after setter: " + customer.getBalance());

        customer.addBalance(5000);
        System.out.println("Balance after deposit: " + customer.getBalance());

        System.out.println("Can afford doll: "
                + customer.canAfford(doll1.getPrice()));

        Order order = new Order(101, doll1.getPrice(), false);

        System.out.println("\nDollstore.Order number: " + order.getOrderNumber());
        System.out.println("Total price: " + order.getTotalPrice());
        System.out.println("Paid before: " + order.getPaid());
        System.out.println("Remaining payment: " + order.remainingPayment());

        order.payOrder();

        System.out.println("Paid after: " + order.getPaid());
        System.out.println("Remaining payment: " + order.remainingPayment());

        System.out.println("\nTotal dolls: " + Doll.getCount());

        scanner.close();
    }
}