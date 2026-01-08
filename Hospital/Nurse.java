package Hospital;

public class Nurse extends person{
    private String shift;
    private double extraallowance;
    
    public Nurse(int id, String name, String shift, double extraallowance){
        super(id, name);
        this.shift=shift;
        this.extraallowance=extraallowance;
    }
    
    public String getshift(){
        return shift;
    }
    
    public void getshift(String shift){
        this.shift=shift;
    }
    
    public double getextrallowance(){
        return extraallowance;
    }
    
    public void setextraallowance(double extraallowance){
        this.extraallowance=extraallowance;
    }
    
    @Override
    public double calculatesalary(){
        return super.calculatesalary()+extraallowance;
    }
    @Override
    public String toString(){
        return super.toString()+",Shift: " +shift+ ",Extra Allowance: "+extraallowance;
    }
}