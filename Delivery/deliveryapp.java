package Delivery;

public class deliveryapp{
    public static void main(String[] args){
        bikedelivery bikepartner=new bikedelivery(101, "Mahesh", 5000, 1000);
        System.out.println(bikepartner);
        System.out.println("Bike Partner Payment: "+bikepartner.calculatepayment());
        System.out.println("Bike Partner Payment with extra orders: "+bikepartner.calculatepayment(5));
        System.out.println();
        
        cardelivery carpartner=new cardelivery(201, "Sitaram", 9000, 3000);
        System.out.println(bikepartner);
        System.out.println("Car Partner Payment: "+carpartner.calculatepayment());
        System.out.println("Car Partner Payment with extra orders: "+carpartner.calculatepayment(3));
        System.out.println();
    }
}