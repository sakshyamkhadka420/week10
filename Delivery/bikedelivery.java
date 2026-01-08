package Delivery;

public class bikedelivery extends deliverypartner{
    private double fuelallowance;
    
    public bikedelivery(int partnerID, String name, double basepay, double fuelallowance){
        super(partnerID, name, basepay);
        this.fuelallowance=fuelallowance;
    }
    
    public double getfuelallowance(){
        return fuelallowance;
    }
    
    public void setfuelallowance(double fuelallowance){
        this.fuelallowance=fuelallowance;
    }
    
    @Override
    public double calculatepayment(){
        return super.calculatepayment()+fuelallowance;
    }
    
    public double calculatepayment(int extraorders){
        return calculatepayment() + (extraorders * 50);
    }
    
    @Override
    public String toString(){
        return super.toString()+", Fuel Allowance: "+fuelallowance;
    }
}