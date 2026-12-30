package labprograms.stackheapdemo02;
class employeedemo{
    int id;
    String name;
    double salary;
    employeedemo(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("ID:"+id);
        System.out.println("NAME:"+name);
        System.out.println("SALARY"+salary);
        System.out.println("-----------------------------");
    }
}


public class employee {
    public static void main(String[] args) {
        employeedemo e1=new employeedemo(1,"sanju",10000000);
        employeedemo e2=new employeedemo(2,"raju",200000);
        employeedemo e3=new employeedemo(3,"thar",250000);
        e1.display();
    }

}
