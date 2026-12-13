class Nonstatic {
    void display(){
        System.out.println("the display was non-static");
    }
    public static void  main(String[] args){
        Nonstatic obj = new Nonstatic();
        obj.display();
    }
}
