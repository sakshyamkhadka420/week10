package Delivery;
public class deliverypartner{
    private int partnerID;
    private String name;
    private double basepay;
    
    public deliverypartner(int partnerID, String name, double basepay){
        this.partnerID=partnerID;
        this.name=name;
        this.basepay=basepay;
    }
    
    public int getpartnerID(){
        return partnerID;
    }
    
    public void setpartnerID(int partnerID){
        this.partnerID=partnerID;
    }
    
    public String getname(){
        return name;
    }
    
    public void setname(){
        this.name=name;
    }
    
    public double getbasepay(){
        return basepay;
    }
    
    public void setbasepay(double basepay){
        this.basepay=basepay;
    }
    
    public double calculatepayment(){
        return basepay;
    }
    
    @Override
    public String toString(){
        return "Partner ID: "+partnerID+",Name: "+name+",Base Pay: "+basepay;
    }
}