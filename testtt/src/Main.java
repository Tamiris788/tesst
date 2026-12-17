public class Main {
    public static void main(String[] args) {
//        Doll dollCleo = new Doll("Monster High", 2010, 15000);
//        System.out.println(dollCleo.franchise);
//        System.out.println(dollCleo.year);
//        System.out.println(dollCleo.price);
//
//        Doll dollKen = new Doll("Barbie", 2013, 150);
//        System.out.println(dollKen.franchise);
//        System.out.println(dollKen.year);
//        System.out.println(dollKen.price);
        Doll dollMerey = new Doll();
        dollMerey.setfranchise("Shymkent");
        System.out.println(dollMerey.getfranchise);

        dollMerey.setyear(2009);
        System.out.println(dollMerey.geyear);

        dollMerey.setprice(8);
        System.out.println(dollMerey.geprice);
    }
}