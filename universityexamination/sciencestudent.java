package universityexamination;
public class sciencestudent extends student{
    private String labwork;
    
    public sciencestudent(int rollno, String name, double marks, String labworks){
        super(rollno, name, marks);
        this.labwork=labwork;
    }
    
    public String getlabwork(){
        return labwork;
    }
    
    public void setlabwork(String labwork){
        this.labwork=labwork;
    }
    
    @Override
    public String calculateresult(){
        return super.calculateresult()+"(Science criteria: "+(getmarks()>=50?"Pass":"Fail")+")";
    }
    
    public String calculateresult(int gracemarks){
        double finalmarks=getmarks()+gracemarks;
        return finalmarks>=50?"Pass with grace":"Fail";
    }
    
    @Override
    public String toString(){
        return super.toString()+", Lab Work: "+labwork;
    }
}