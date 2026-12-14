 class supermethod {
    void display(){
        int a = 10;
        int b = 20;
        System.out.println(a+b);
    }
}
class extra extends supermethod{
    void display(){
        int b = 20;
        System.out.println(b);
    }
    void show(){
        super.display();
        display();
    }
}
public class supermethod1{
    public static void main(String[] args){
        extra obj = new extra();
        obj.show();
    }
}
