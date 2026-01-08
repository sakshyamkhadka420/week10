package ecommerce;


public class normalorder extends order{
    private double deliverycharge;
    
    public normalorder(int orderid, String customername, double amount, double deliverycharge){
        super(orderid, customername, amount);
        this.deliverycharge=deliverycharge;
    }
    
    public double getdeliverycharge(){
        return deliverycharge;
    }
    
    public void setdeliverycharge(double deliverycharge){
        this.deliverycharge=deliverycharge;
    }
    
    @Override
    public double calculatefinalamount(){
        return super.calculatefinalamount()+deliverycharge;
    }
    
    public double calculatefinalamount(double discountamount){
        return super.calculatefinalamount(discountamount)+deliverycharge;
    }
    
    @Override
    public String toString(){
        return super.toString()+",Delivery Charge: "+deliverycharge;
    }
}