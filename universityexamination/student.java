package universityexamination;

public class student{
    private int rollno;
    private String name;
    private double marks;
    
    public student(int rollNo, String name, double marks){
        this.rollno=rollno;
        this.name=name;
        this.marks=marks;
    }
    
    public int getrollno(){
        return rollno;
    }
    
    public void setrollno(int rollno){
        this.rollno=rollno;
    }
    
    public String getname(){
        return name;
    }
    
    public void setname(String name){
        this.name=name;
    }
    
    public double getmarks(){
        return marks;
    }
    
    public void setmarks(double marks){
        this.marks=marks;
    }
    
    public String calculateresult(){
        return marks >= 40?"Pass":"Fail";
    }
    
    @Override
    public String toString(){
        return "Roll No: "+ rollno + ",Name: "+name+",marks: "+ marks;
    }
}