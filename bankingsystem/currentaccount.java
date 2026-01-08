package bankingsystem;
public class currentaccount extends account{
    private double transactionfee;
    
    public currentaccount(int accountno, String holdername, double balance, double transactionfee){
        super(accountno, holdername, balance);
        this.transactionfee=transactionfee;
    }
    
    public double gettransactionfee(){
        return transactionfee;
    }
    
    public void settransactionfee(double transactionfee){
        this.transactionfee=transactionfee;
    }
    
    @Override
    public double calculateinterest(){
        return super.calculateinterest() - transactionfee;
    }
    
    @Override
    public String toString(){
        return super.toString()+",Transaction Fee: "+transactionfee;
    }
}