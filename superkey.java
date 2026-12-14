public class superkey {
    int nume  = 100;
}
class sub extends superkey{
    int nume = 200;
    void show()
{
    System.out.println(nume);
    System.out.println(super.nume);
}
public static void main(String[] args){
    sub obj1 = new sub();
        obj1.show();
    
}
}
