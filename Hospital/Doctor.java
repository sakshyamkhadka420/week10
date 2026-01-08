package Hospital;
public class Doctor extends person{
    private String specialization;
    private double consultationfee;
    
    public Doctor(int id, String name, String specialization, double consultationfee){
        super(id, name);
        this.specialization=specialization;
        this.consultationfee=consultationfee;
    }
    public String getspecialization(){
        return specialization;
    }
    public void getspecialization(String specialization){
        this.specialization=specialization;
    }
    public double getconsultationfee(){
        return consultationfee;
    }
    public void setconsultationfee(double consultationfee){
        this.consultationfee=consultationfee;
    }
    @Override
    public double calculatesalary(){
        return super.calculatesalary()+consultationfee;
    }
    public double calculatesalary(int emergencycases){
        return calculatesalary()+(emergencycases * 500);
    }
    @Override
    public String toString(){
        return super.toString() + "Specialization: "+ specialization + ", Consultation Fee: "+consultationfee;
    }
}