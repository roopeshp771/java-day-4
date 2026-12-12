class Overloading {
    Overloading(){
        System.out.println("NO arguments");
    }    
    Overloading(int a){
        System.out.println(a);
    }
    Overloading(String str){
        System.out.println(str);
    }
}
class Overloadingcon{
    public static void main(String[] args){
        Overloading n = new Overloading();
        Overloading obj = new Overloading(24);
        Overloading obj1 = new Overloading("heat tea");
    }
}
