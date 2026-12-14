final class finalclass {
    int num = 76;
    void show(){
        System.out.println("the number process:"+num);
        
    }
}
class geow extends finalclass{
    void show1(){
        System.out.println("hello");
    }
    public static void main(String[] args){
        geow obj = new geow();
        obj.show();
        obj.show1();
}
}
