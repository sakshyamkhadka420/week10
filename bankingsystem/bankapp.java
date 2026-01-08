package bankingsystem;
public class bankapp{
    public static void main(String[]args){
    savingsaccount sa=new savingsaccount(101, "Amit",80000,200);
    System.out.println(sa);
    System.out.println("Savings Interest: "+sa.calculateinterest());
    System.out.println("Savings Interest (custom rate 5%): "+sa.calculateinterest(0.05));
    
    System.out.println();
    
    currentaccount ca=new currentaccount(201, "Ramkumar",50000,150);
    System.out.println(ca);
    System.out.println("Current Interest: "+ca.calculateinterest());
    System.out.println("Current Interest (custom rate 5%): "+ca.calculateinterest(0.05));
    
    
} 
}