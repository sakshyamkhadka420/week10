package bankingsystem;
public class account
{
    private int accountno;
    private String holdername;
    private double balance;
    
    public account(int accountno, String holdername, double balance){
        this.accountno=accountno;
        this.holdername=holdername;
        this.balance=balance;
    }
    
    public int getaccountno(){
        return accountno;
    }
    
    public String getholdername(){
        return holdername;
    }
    
    public void setholdername(String holdername){
        this.holdername=holdername;
    }
    
    public double getbalance(){
        return balance;
    }
    
    public void setbalance(double balance){
        this.balance=balance;
    }
    
    public double calculateinterest(){
        return balance * 0.02;
    }
    
    public double calculateinterest(double rate){
        return balance * rate;
    }
    
    @Override
    public String toString(){
        return "Account No: "+ accountno + " , Holder: " +holdername+ ", Balance: "+balance;
    }
}