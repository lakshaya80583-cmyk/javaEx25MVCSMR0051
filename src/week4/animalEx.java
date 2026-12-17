package week4;
class Tiger{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void eat(int bisler){
        System.out.println(bisler);
    }
}

public class animalEx {
    public static void main(String[] args){
        Tiger obj=new Tiger();
        obj.eat();
        obj.eat("suguna chicken");
        obj.eat(100);

    }
}
