package Delivery;

public class cardelivery extends deliverypartner{
    private double maintainanceallowance;
    public cardelivery(int partnerID, String name, double basepay, double maintainallowance){
        super(partnerID, name, basepay);
        this.maintainanceallowance=maintainanceallowance;
    }
    
    public double getmaintainanceallowance(){
        return maintainanceallowance;
    }
    
    public void setmaintainanceallowance(double maintainanceallowance){
        this.maintainanceallowance=maintainanceallowance;
    }
    
    @Override
    public double calculatepayment(){
        return super.calculatepayment() + maintainanceallowance;
    }
    
    public double calculatepayment(int extraorders){
        return calculatepayment()+(extraorders * 100);
    }
    
    @Override
    public String toString(){
        return super.toString() + ",Maintainance Allowance: "+maintainanceallowance;
    }
}