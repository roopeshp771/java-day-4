class parent {
    parent(){
        System.out.println("happy birthday");
    }
}
class child extends parent{
    child(){
        super();
        System.out.println("thank you");
    }
}
public class supercon{
    public static void main(String[] args) {
        child obj = new child();
    }
}
