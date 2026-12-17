package week2;
class student{
    int id;
    String name;

    public student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class studentExample {
    public static void main(String[] args){
        student obj=new student(1,"Akshaya");
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
