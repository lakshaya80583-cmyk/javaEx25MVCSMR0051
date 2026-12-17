package week4;
class Ammamma{
    void chubby(){
        System.out.println("so cute");
    }
}
class Amma extends Ammamma{

}
class son extends Amma {
    void engineer(){
        System.out.println("i am engineer");
    }
}

public class familyEx {
    public static void main(){
        //Ammamma obj=new Ammamma();
        //obj.chubby();
        son obj=new son();
        obj.engineer();

    }
}
