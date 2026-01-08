package universityexamination;

public class managementstudent extends student{
    private String project;
    
    public managementstudent(int rollno, String name, double marks, String labworks){
        super(rollno, name, marks);
        this.project=project;
    }
    
    public String getproject(){
        return project;
    }
    
    public void setproject(String project){
        this.project=project;
    }
    
    @Override
    public String calculateresult(){
        return super.calculateresult()+"(Management criteria: "+(getmarks()>=45?"Pass":"Fail")+")";
    }
    
    public String calculateresult(int gracemarks){
        double finalmarks=getmarks()+gracemarks;
        return finalmarks>=45?"Pass with grace":"Fail";
    }
    
    @Override
    public String toString(){
        return super.toString()+", Project: "+project;
    }
}