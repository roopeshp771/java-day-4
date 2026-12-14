class Finalmethod {
    final void display(){
        System.out.println("the display");
    }
}
public class hit extends Finalmethod{
    void display1(){
        System.out.println("the display two");
    }
    public static void main(String[] args){
        Finalmethod obj1 = new Finalmethod();
        obj1.display();
    }
}

