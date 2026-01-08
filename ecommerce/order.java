package ecommerce;
public class order{
    private int orderid;
    private String customername;
    private double amount;
    
    public order(int orderid, String customername, double amount){
        this.orderid=orderid;
        this.customername=customername;
        this.amount=amount;
    }
    
    public int getorderid(){
        return orderid;
    }
    
    public void setorderid(int orderid){
        this.orderid=orderid;
    }
    
    public String getcustomername(){
        return customername;
    }
    
    public void setcustomername(){
        this.customername=customername;
    }
    
    public double getamount(){
        return amount;
    }
    
    public void setamount(double amount){
        this.amount=amount;
    }
    
    public double calculatefinalamount(){
        return amount;
    }
    
    public double calculatefinalamount(double discountamount){
        return amount-discountamount;
    }
    
    @Override
    public String toString(){
        return "Order ID: "+orderid+",Customer: "+customername+", Amount: "+amount;
    }
}