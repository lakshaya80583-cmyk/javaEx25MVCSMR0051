package week3;
class Employee{
    int id;

    public Employee() {
    }

    public Employee(int id) {
        this.id = id;


    }
    void callAnotherMethod(){
        this.callingMethod();
    }
    void callingMethod(){
        System.out.println("calling method");
    }
    void act(Employee obj){
        System.out.println(obj.id);
    }
    void callMethod(){
        act(this);
    }
}

public class ThisNote {
    public static void main(String[] args) {
        Employee obj=new Employee(10);

        obj.callAnotherMethod();


    }
}
