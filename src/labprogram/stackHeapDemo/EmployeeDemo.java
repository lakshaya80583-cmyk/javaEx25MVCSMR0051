package labprogram.stackHeapDemo;
class Employee{
    int id;
    String name;
    double salary;
    Employee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;

    }
    void disply(){
        System.out.println("id:"+id);
        System.out.println("name:"+name);
        System.out.println("salary:"+salary);
        System.out.println("------------------");
    }
}
public class EmployeeDemo {
    public static void main(String[] args){
        Employee e1=new Employee(1,"Akki",2000);
        Employee e2=new Employee(2,"nikki",4000);
        Employee e3=new Employee(3,"gangothri",5000);
        e1.disply();
        e2.disply();
        e3.disply();
    }

}
