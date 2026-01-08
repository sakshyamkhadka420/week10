package bankingsystem;
public class savingsaccount extends account{
    private double savingsbonus;
    
    public savingsaccount(int accountno, String holdername, double balance, double savingsbonus){
        super(accountno, holdername, balance);
        this.savingsbonus=savingsbonus;
    }
    
    public double getsavingsbonus(){
        return savingsbonus;
    }
    
    public void setSavingsBonus(double savingsbonus){
        this.savingsbonus=savingsbonus;
    }
    
    @Override
    public double calculateinterest(){
        return super.calculateinterest()+savingsbonus;
    }
    
    @Override
    public String toString(){
        return super.toString()+", Savings Bonus: "+savingsbonus;
    }
}