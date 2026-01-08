package Hospital;
public class person{
    private int id;
    private String name;
    
    public person(int id, String name){
        this.id=id;
        this.name=name;
    }
    
    public int getid(){
        return id;
    }
    
    public void setid(int id){
        this.id=id;
    }
    
    public String getname(){
        return name;
    }
    
    public void setname(String name){
        this.name=name;
    }
    
    public double calculatesalary(){
        return 0.0;
    }
    
    @Override
    public String toString(){
        return "ID: " +id + ", Name: "+name;
    }
}