package ecommerce;
public class orderapp{
    public static void main(String[]args){
        normalorder n1=new normalorder(101, "John", 2300, 150);
        System.out.println(n1);
        System.out.println("Final amount(Normal): "+n1.calculatefinalamount());
        System.out.println("Final amount(Normal with discount 200): "+n1.calculatefinalamount(200));
        
        premiumorder p1=new premiumorder(201, "Alice", 3000, 250);
        System.out.println(p1);
        System.out.println("Final amount(Premium): "+p1.calculatefinalamount());
        System.out.println("Final amount(Premium with discount 300): "+p1.calculatefinalamount(300));
    }
}