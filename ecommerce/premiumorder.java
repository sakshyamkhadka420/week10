package ecommerce;
public class premiumorder extends order{
    private double membershipdiscount;
    
    public premiumorder(int orderid, String customername, double amount, double membershipdiscount){
        super(orderid, customername, amount);
        this.membershipdiscount=membershipdiscount;
    }
    
    public double getmembershipdiscount(){
        return membershipdiscount;
    }
    
    public void setmembershipdiscount(double membershipdiscount){
        this.membershipdiscount=membershipdiscount;
    }
    
    @Override
    public double calculatefinalamount(){
        return super.calculatefinalamount()-membershipdiscount;
    }
    
    public double calculatefinalamount(double discountamount){
        return super.calculatefinalamount(discountamount)-membershipdiscount;
    }
    
    @Override
    public String toString(){
        return super.toString()+",Membership Discount: "+membershipdiscount;
    }
}