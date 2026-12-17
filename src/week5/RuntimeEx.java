package week5;

class AkshayaDad{
    void laddu(){
        System.out.println("AkshayaDad won");
    }
}

class Akshaya extends AkshayaDad{
    void laddu(){
        System.out.println("Akshaya won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimeEx{
    public static void main(String[] args){
        AkshayaDad obj1=new AkshayaDad();
        obj1.laddu();
        Akshaya obj=new Akshaya();
        obj.jumka();
    }
}
/*
AkshayaDad obj=new Akshaya();
reference           actual object
 */

