abstract class Abstract {
    abstract void sound();
}
class Dog extends Abstract{
    void sound(){
        System.out.println("The dogs barks");
    }

    public static void main(String[] args){
        Dog obj = new Dog();
        obj.sound();
    }
}