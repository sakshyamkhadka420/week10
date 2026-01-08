package Hospital;
public class hospitalapp{
    public static void main(String[]args){
        Doctor doc1=new Doctor(101, "Dr. Rohit", "Cardiologist",2000);
        System.out.println(doc1);
        System.out.println("Doctor Salary: "+doc1.calculatesalary());
        System.out.println("Doctor Salary with emergencies: "+doc1.calculatesalary(3));
        
        System.out.println();
        
        Nurse n1=new Nurse(201, "Nurse Elizabeth", "Night", 900);
        System.out.println(n1);
        System.out.println("Nurse Salary:"+n1.calculatesalary());
    }
}