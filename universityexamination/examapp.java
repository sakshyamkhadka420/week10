package universityexamination;
public class examapp{
    public static void main(String[]args){
        sciencestudent s1=new sciencestudent(101,"Samrat",47,"Physics lab");
        System.out.println(s1);
        System.out.println("Result: "+s1.calculateresult());
        System.out.println("Result with grace marks: "+s1.calculateresult(5));
        
        
        managementstudent m1=new managementstudent(201,"Birat",47,"Marketing project");
        System.out.println(m1);
        System.out.println("Result: "+m1.calculateresult());
        System.out.println("Result with grace marks: "+m1.calculateresult(5));
    }
}