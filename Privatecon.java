class Omega {
    private int age=60;
    void Omega(){
        System.out.println(age);
    } 
}
class Privatecon{
    public static void main(String[] args){
        Omega o = new Omega();
        o.Omega();
    }
}